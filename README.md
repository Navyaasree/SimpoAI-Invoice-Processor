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

## Engineering & AI Log

### 1. Technology Stack

- Frontend: Angular, TypeScript, HTML and CSS.
- Backend: Java 21 and Spring Boot 4.2.0.
- Database: MySQL 8.0.
- ORM: Spring Data JPA.
- API: REST APIs.
- Build tool: Maven.
- AI development assistance: ChatGPT.

The frontend is organized as an Angular application, while the backend follows a layered structure with controllers, services, repositories and entities.

### 2. AI Integration

This project uses simulated AI extraction, which is permitted under Option 3 of the assignment.

The `InvoiceAIService.java` class simulates invoice extraction using predefined values after approximately three seconds.

The service extracts or assigns:
- Vendor name
- Invoice amount
- Invoice date
- Confidence score for each field

The processing is performed asynchronously using Spring's `@Async` functionality.

No external AI model or provider API key is currently used. The database password is supplied to Spring Boot through the `DB_PASSWORD` environment variable.

### 3. Rejected Code and Improvement

During development, I identified that using arrow functions directly inside Angular template expressions for calculating invoice statistics was not a suitable approach.

Representative rejected pattern:

```typescript
{{ invoices.filter(i => i.status === 'APPROVED').length }}
```

Instead, I moved the calculation logic into TypeScript getter methods in `app.ts`, such as:

- `totalInvoices`
- `processingCount`
- `pendingCount`
- `approvedCount`
- `rejectedCount`

This keeps the Angular templates cleaner and makes the dashboard easier to maintain.

### 4. Design Choices

**Why asynchronous processing?**

Invoice extraction can take time. Instead of keeping the upload request waiting for the entire extraction process, the backend first saves the invoice with PROCESSING status and then starts background processing using `@Async`.

**How the UI handles application states:**

- PROCESSING: Indicates that invoice processing is in progress.
- PENDING_REVIEW: Displays extracted information in editable fields.
- APPROVED: Indicates that the user approved the invoice.
- REJECTED: Indicates that the user rejected the invoice.

The human reviewer can correct extracted information before approving the invoice.

### 5. Hardest Bug and Solution

One of the challenges during development was integrating the Angular frontend with the Spring Boot backend and ensuring that invoice status changes were correctly reflected in the dashboard.

I also encountered issues while testing multipart file uploads through PowerShell.

I addressed these issues by:
- Configuring Angular's HTTP client.
- Correcting the frontend API integration.
- Implementing multipart file upload handling.
- Using asynchronous invoice processing.
- Testing the upload, review, approval and rejection APIs.
- Verifying that updated invoice records were saved in MySQL.

The final tests confirmed that invoice uploads, human review, approval and rejection worked successfully.

### 6. Use of ChatGPT

ChatGPT was used as a development assistant for understanding requirements, generating initial code structures, debugging errors, improving frontend integration, preparing documentation and explaining technical concepts.

The implementation, integration, testing and final project decisions were reviewed during development.

### 7. Current Limitations

- AI extraction uses predefined simulated values instead of actual OCR.
- Confidence scores are simulated.
- External AI model integration is not implemented.
- Internal extraction failure retry functionality is not yet implemented.

These features can be considered for future improvements.
