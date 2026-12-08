import { Routes } from '@angular/router';
import { DashboardComponent } from './dashboard/dashboard';
import { EnrolmentComponent } from './enrolment/enrolment';

export const routes: Routes = [
  { path: '', redirectTo: 'dashboard', pathMatch: 'full' },
  { path: 'dashboard', component: DashboardComponent },
  { path: 'enrol', component: EnrolmentComponent }
];