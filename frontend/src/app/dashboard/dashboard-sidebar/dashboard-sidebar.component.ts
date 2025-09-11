import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';
import { SharedService } from '../../Services/sharedService.service';
import { RouterModule } from '@angular/router';

@Component({
  selector: 'app-dashboard-sidebar',
  standalone: true,
  imports: [CommonModule, RouterModule],
  templateUrl: './dashboard-sidebar.component.html',
  styleUrl: './dashboard-sidebar.component.scss'
})
export class DashboardSidebarComponent {

  sidebarOpen = false;
  constructor(private sharedService: SharedService){
    sharedService.isOpen$.subscribe((value)=>{
          this.sidebarOpen = value;  
    })

    
  }

}
