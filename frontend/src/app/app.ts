
import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { HttpClient } from '@angular/common/http';

interface Invoice {
  id: number;
  originalFileName: string;
  vendorName: string | null;
  amount: number | null;
  invoiceDate: string | null;
  vendorConfidence: number | null;
  amountConfidence: number | null;
  dateConfidence: number | null;
  status: string;
  createdAt: string;
}

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './app.html',
  styleUrl: './app.css',
})
export class App implements OnInit {

  private apiUrl = 'http://localhost:8080/api/invoices';

  selectedFile: File | null = null;
  errorMessage = '';
  successMessage = '';

  isUploading = false;

  invoices: Invoice[] = [];

  constructor(private http: HttpClient) {}

  // Dashboard Statistics

  get totalInvoices(): number {
    return this.invoices.length;
  }

  get processingCount(): number {
    return this.invoices.filter(
      invoice => invoice.status === 'PROCESSING'
    ).length;
  }

  get pendingCount(): number {
    return this.invoices.filter(
      invoice => invoice.status === 'PENDING_REVIEW'
    ).length;
  }

  get approvedCount(): number {
    return this.invoices.filter(
      invoice => invoice.status === 'APPROVED'
    ).length;
  }

  get rejectedCount(): number {
    return this.invoices.filter(
      invoice => invoice.status === 'REJECTED'
    ).length;
  }

  // Load invoices when application starts

  ngOnInit(): void {
    this.loadInvoices();
  }

  // Get all invoices from Spring Boot

  loadInvoices(): void {
    this.http.get<Invoice[]>(this.apiUrl).subscribe({
      next: (data) => {
        this.invoices = data;
        this.errorMessage = '';
      },
      error: (error) => {
        console.error('Error loading invoices:', error);
        this.errorMessage =
          'Unable to load invoices. Please check the backend connection.';
      }
    });
  }

  // Select file

  onFileSelected(event: Event): void {
    const input = event.target as HTMLInputElement;
    const file = input.files?.[0];

    if (file) {
      this.validateFile(file);
    }
  }

  // Drag over

  onDragOver(event: DragEvent): void {
    event.preventDefault();
  }

  // Drop file

  onDrop(event: DragEvent): void {
    event.preventDefault();

    const file = event.dataTransfer?.files[0];

    if (file) {
      this.validateFile(file);
    }
  }

  // Validate uploaded file

  validateFile(file: File): void {

    const allowedTypes = [
      'application/pdf',
      'image/png',
      'image/jpeg'
    ];

    if (!allowedTypes.includes(file.type)) {
      this.selectedFile = null;
      this.errorMessage =
        'Invalid file! Please select a PDF, JPG or PNG.';
      return;
    }

    if (file.size > 10 * 1024 * 1024) {
      this.selectedFile = null;
      this.errorMessage =
        'File size must be less than 10 MB.';
      return;
    }

    this.selectedFile = file;
    this.errorMessage = '';
    this.successMessage = '';
  }

  // Upload invoice

  uploadInvoice(): void {

    if (!this.selectedFile || this.isUploading) {
      return;
    }

    const formData = new FormData();

    formData.append('file', this.selectedFile);

    this.isUploading = true;
    this.errorMessage = '';
    this.successMessage = '';

    this.http.post<Invoice>(
      `${this.apiUrl}/upload`,
      formData
    ).subscribe({

      next: (response) => {

        this.successMessage =
          'Invoice uploaded successfully! AI processing started.';

        this.selectedFile = null;
        this.isUploading = false;

        this.loadInvoices();
      },

      error: (error) => {

        console.error('Upload failed:', error);

        this.errorMessage =
          error.error?.error ||
          'Invoice upload failed. Please try again.';

        this.isUploading = false;
      }
    });
  }

  // Update invoice after human review

  reviewInvoice(
    id: number,
    vendorName: string,
    amount: number,
    invoiceDate: string
  ): void {

    if (!vendorName.trim() || !Number.isFinite(amount) || amount <= 0 || !invoiceDate) {
      this.errorMessage = 'Please enter a valid vendor, amount and invoice date.';
      return;
    }

    const updatedInvoice = {
      vendorName: vendorName.trim(),
      amount: amount,
      invoiceDate: invoiceDate
    };

    this.errorMessage = '';
    this.successMessage = '';

    this.http.put<Invoice>(
      `${this.apiUrl}/${id}/review`,
      updatedInvoice
    ).subscribe({

      next: () => {

        this.successMessage =
          'Invoice details updated successfully.';

        this.loadInvoices();
      },

      error: (error) => {

        this.errorMessage =
          error.error?.error ||
          'Unable to update invoice details.';
      }
    });
  }

  // Approve invoice

  approveInvoice(id: number): void {

    this.errorMessage = '';
    this.successMessage = '';

    this.http.put<Invoice>(
      `${this.apiUrl}/${id}/approve`,
      {}
    ).subscribe({

      next: () => {

        this.successMessage =
          'Invoice approved successfully.';

        this.loadInvoices();
      },

      error: (error) => {

        this.errorMessage =
          error.error?.error ||
          'Unable to approve invoice.';
      }
    });
  }

  // Reject invoice

  rejectInvoice(id: number): void {

    this.errorMessage = '';
    this.successMessage = '';

    this.http.put<Invoice>(
      `${this.apiUrl}/${id}/reject`,
      {}
    ).subscribe({

      next: () => {

        this.successMessage =
          'Invoice rejected successfully.';

        this.loadInvoices();
      },

      error: (error) => {

        this.errorMessage =
          error.error?.error ||
          'Unable to reject invoice.';
      }
    });
  }
}
