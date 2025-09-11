import { Component } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { DashboardHeaderComponent } from '../dashboard-header/dashboard-header.component';
import { DashboardSidebarComponent } from '../dashboard-sidebar/dashboard-sidebar.component';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-dashboard-routing',
  standalone: true,
  imports: [RouterOutlet, DashboardHeaderComponent, DashboardSidebarComponent, CommonModule],
  templateUrl: './dashboard-routing.component.html',
  styleUrl: './dashboard-routing.component.scss'
})
export class DashboardRoutingComponent {

}
