import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({ providedIn: 'root' })
export class ApiService {
  private baseUrl = 'http://localhost:8080/api';
  constructor(private http: HttpClient) {}

  getCourses(): Observable<any> { return this.http.get(`${this.baseUrl}/courses`); }
  addCourse(course: any): Observable<any> { return this.http.post(`${this.baseUrl}/courses`, course); }
  getBatches(): Observable<any> { return this.http.get(`${this.baseUrl}/batches`); }
  addBatch(batch: any): Observable<any> { return this.http.post(`${this.baseUrl}/batches`, batch); }
  getEnrolments(): Observable<any> { return this.http.get(`${this.baseUrl}/enrolments`); }
  addEnrolment(enrolment: any): Observable<any> { return this.http.post(`${this.baseUrl}/enrolments`, enrolment); }
}