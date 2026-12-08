import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { ApiService } from '../services/api';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-dashboard',
  standalone: true,
  imports: [CommonModule],
  template: `
    <div class="container mt-5">
      <h1>Institute Dashboard</h1>
      <div class="row mt-4">
        <div class="col-md-4"><div class="card p-3 bg-primary text-white"><h3>Total Courses: {{ courseCount }}</h3></div></div>
        <div class="col-md-4"><div class="card p-3 bg-success text-white"><h3>Total Batches: {{ batchCount }}</h3></div></div>
        <div class="col-md-4"><div class="card p-3 bg-warning text-dark"><h3>Total Enrolments: {{ enrolCount }}</h3></div></div>
      </div>
    </div>
  `
})
export class DashboardComponent implements OnInit {
  courseCount = 0; 
  batchCount = 0; 
  enrolCount = 0;

  constructor(private api: ApiService, private cdr: ChangeDetectorRef) {}

  ngOnInit() {
    this.api.getCourses().subscribe(data => {
      this.courseCount = data.length;
      this.cdr.detectChanges(); // Forces UI to update
    });
    this.api.getBatches().subscribe(data => {
      this.batchCount = data.length;
      this.cdr.detectChanges();
    });
    this.api.getEnrolments().subscribe(data => {
      this.enrolCount = data.length;
      this.cdr.detectChanges();
    });
  }
}