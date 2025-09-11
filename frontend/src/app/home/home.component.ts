import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';

@Component({
  selector: 'app-home',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './home.component.html',
  styleUrl: './home.component.scss'
})
export class HomeComponent {

  features = [
    {
      icon: '📊',
      title: 'Advanced Analytics',
      description: 'Get comprehensive insights into your spending patterns with interactive charts, trend analysis, and detailed financial reports.'
    },
    {
      icon: '🎯',
      title: 'Smart Budgeting',
      description: 'Set intelligent budget goals with AI-powered recommendations and real-time tracking to stay on top of your finances.'
    },
    {
      icon: '📱',
      title: 'Mobile Optimized',
      description: 'Access your financial data anywhere with our fully responsive design that works perfectly on all devices.'
    },
    {
      icon: '🔒',
      title: 'Bank-Level Security',
      description: 'Your financial data is protected with enterprise-grade encryption and multi-factor authentication.'
    },
    {
      icon: '⚡',
      title: 'Real-Time Sync',
      description: 'All your transactions and data sync instantly across all your devices with lightning-fast performance.'
    },
    {
      icon: '🎨',
      title: 'Beautiful Interface',
      description: 'Enjoy a stunning, intuitive interface designed for the best user experience and maximum productivity.'
    }
  ];

  stats = [
    { number: '50K+', text: 'Happy Users' },
    { number: '$10M+', text: 'Money Tracked' },
    { number: '500K+', text: 'Transactions' },
    { number: '99.9%', text: 'Uptime' }
  ];

}
