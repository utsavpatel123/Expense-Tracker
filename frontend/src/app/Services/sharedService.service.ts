import { Injectable } from '@angular/core';
import { BehaviorSubject } from 'rxjs';

@Injectable({
  providedIn: 'root' // This makes the service available globally
})

export class SharedService {
 
// Subject to track the isOpen state, initialized to 'true'
private isOpenSubject = new BehaviorSubject<boolean>(false); // Initial state

// Observable to expose the isOpen state for external subscriptions
isOpen$ = this.isOpenSubject.asObservable(); // Expose observable

constructor() {}

  // Method to update the isOpen state with the provided valued
  setIsOpen(value: boolean) {
    this.isOpenSubject.next(value); // Update the isOpen state
  }

} 
