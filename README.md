# Simpo.ai – Human-in-the-Loop Invoice Processor

## Project Overview

The Human-in-the-Loop Invoice Processor is a web-based application that simplifies invoice processing through automated data extraction and human verification.

Users can upload invoices, view extracted information, edit incorrect details, and approve or reject invoices through a simple dashboard.

## Key Features

- Upload invoice files in PDF, JPG, and PNG formats.
- Automated invoice processing with simulated AI extraction.
- Extract vendor name, invoice amount, and invoice date.
- Display confidence scores for extracted fields.
- Human review and editing of extracted information.
- Approve or reject invoices.
- Track invoice status in a dashboard.
- Store invoice information in a MySQL database.

## Technology Stack

**Frontend**
- Angular
- TypeScript
- HTML
- CSS

**Backend**
- Java 21
- Spring Boot
- Spring Data JPA
- REST APIs
- Maven

**Database**
- MySQL 8.0

## Application Workflow

1. User uploads an invoice.
2. The backend validates and stores the uploaded file.
3. The invoice is initially marked as PROCESSING.
4. The simulated AI extraction service processes the invoice asynchronously.
5. Extracted details and confidence scores are saved in the database.
6. The invoice status changes to PENDING_REVIEW.
7. The user reviews and edits the extracted information.
8. The user approves or rejects the invoice.
9. The updated status is reflected on the dashboard.

## Invoice Statuses

| Status | Description |
|---|---|
| PROCESSING | Invoice is being processed |
| PENDING_REVIEW | Waiting for human verification |
| APPROVED | Invoice approved by the user |
| REJECTED | Invoice rejected by the user |

## API Endpoints

| Method | Endpoint | Purpose |
|---|---|---|
| GET | `/api/invoices` | Get all invoices |
| GET | `/api/invoices/{id}` | Get invoice by ID |
| POST | `/api/invoices/upload` | Upload an invoice |
| PUT | `/api/invoices/{id}/review` | Update extracted details |
| PUT | `/api/invoices/{id}/approve` | Approve an invoice |
| PUT | `/api/invoices/{id}/reject` | Reject an invoice |

## Project Structure

```text
SimpoAI-Invoice-Processor/
│
├── frontend/
│   └── Angular application
│
├── invoice-processor/
│   └── Spring Boot backend
│
├── README.md
└── .gitignore
```

## How to Run the Project

### Prerequisites

- Java 21
- Node.js and npm
- Angular CLI
- MySQL 8.0

### 1. Database Setup

Create a MySQL database:

```sql
CREATE DATABASE simpo_invoice_db;
```

Configure the database connection in `application.properties`.

Set the `DB_PASSWORD` environment variable to your local MySQL password before starting the backend.

### 2. Start the Backend

Open a terminal inside `invoice-processor` and run:

```powershell
.\mvnw.cmd spring-boot:run
```

Backend URL:

`http://localhost:8080`

### 3. Start the Frontend

Open another terminal inside `frontend` and run:

```powershell
npm install
ng serve
```

Frontend URL:

`http://localhost:4200`

## Current AI Extraction Implementation

The current version uses simulated AI extraction with predefined invoice values and confidence scores to demonstrate the asynchronous processing and human-review workflow.

It does not yet perform actual OCR or extract text directly from uploaded PDF or image files. The architecture can be extended in the future by integrating an OCR service or an AI-based document extraction model.

## Future Enhancements

- Integrate OCR for actual invoice text extraction.
- Use an AI model to identify invoice fields.
- Improve confidence-based validation.
- Add user authentication and role-based access.
- Support more invoice formats.
- Add invoice search and filtering.

## Conclusion

This project demonstrates a Human-in-the-Loop invoice processing workflow by combining a web-based interface, REST APIs, asynchronous processing, and database management. It provides a foundation for building more advanced AI-powered document processing systems.
