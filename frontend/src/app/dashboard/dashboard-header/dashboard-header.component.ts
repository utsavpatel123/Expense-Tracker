import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';
import { SharedService } from '../../Services/sharedService.service';

@Component({
  selector: 'app-dashboard-header',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './dashboard-header.component.html',
  styleUrl: './dashboard-header.component.scss',
})
export class DashboardHeaderComponent {
  constructor(private sharedService: SharedService) {}

  isOpenSideBar = false; // start closed

  toggleSidebar() {
    this.isOpenSideBar = !this.isOpenSideBar; // flip value
    this.sharedService.setIsOpen(this.isOpenSideBar); // send new value
    console.log(this.isOpenSideBar); 
  }

}
