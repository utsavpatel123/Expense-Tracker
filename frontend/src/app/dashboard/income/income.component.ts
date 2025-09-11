import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';

@Component({
  selector: 'app-income',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './income.component.html',
  styleUrl: './income.component.scss'
})
export class IncomeComponent {

    showIncomeModal = false;

  // Dummy Income Sources (replace with backend later)
  incomeSources = [
    { icon: '💼', name: 'Salary', frequency: 'Monthly', amount: 5000 },
    { icon: '🎁', name: 'Bonus', frequency: 'Quarterly', amount: 1500 },
    { icon: '📊', name: 'Investments', frequency: 'Monthly', amount: 2000 },
    { icon: '🏠', name: 'Rental Income', frequency: 'Monthly', amount: 1000 },
  ];

}
