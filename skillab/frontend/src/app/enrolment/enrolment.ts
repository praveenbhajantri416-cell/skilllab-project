import { Component } from '@angular/core';
import { ApiService } from '../services/api';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-enrolment',
  standalone: true,
  imports: [CommonModule, FormsModule],
  template: `
    <div class="container mt-5">
      <h2>Enrol Student</h2>
      <div class="card p-4 shadow-sm">
        <div class="mb-3">
          <label>Student ID</label>
         <input type="text" [(ngModel)]="studentId" class="form-control" placeholder="Enter Student ID" required>
          <label>Batch ID</label>
          <input type="text" [(ngModel)]="batchId" class="form-control" placeholder="Enter Batch ID">
        </div>
        <button (click)="onSubmit()" class="btn btn-primary">Enrol</button>
      </div>
      
      <div class="mt-3">
        <p class="text-success fw-bold" *ngIf="successMsg">{{ successMsg }}</p>
        <p class="text-danger fw-bold" *ngIf="errorMsg">{{ errorMsg }}</p>
      </div>
    </div>
  `
})
export class EnrolmentComponent {
  studentId: string = '';
  batchId: string = '';
  successMsg = ''; 
  errorMsg = '';

  constructor(private api: ApiService) {}

  onSubmit() {
    if (this.studentId && this.batchId) {
      const payload = {
        student: { studentId: Number(this.studentId) },
        batch: { batchId: Number(this.batchId) },
        enrolmentDate: new Date().toISOString().split('T')[0]
      };
      
      this.api.addEnrolment(payload).subscribe({
        next: () => { 
          this.successMsg = 'Student enrolled successfully!'; 
          this.errorMsg = ''; 
          this.studentId = '';
          this.batchId = '';
        },
        error: (err) => { 
          // This prints the exact error from Spring Boot
          console.error(err);
          this.errorMsg = typeof err.error === 'string' ? err.error : 'Error: Database is empty or IDs do not exist.'; 
          this.successMsg = ''; 
        }
      });
    }
  }
}