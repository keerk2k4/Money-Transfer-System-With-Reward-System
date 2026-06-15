import { Component } from '@angular/core';
import { Router } from '@angular/router';
import { Accountservice } from '../accountservice';
import { TransferResponse } from '../transfer-response';

@Component({
  selector: 'app-transfer',
  standalone: false,
  templateUrl: './transfer.html',
  styleUrl: './transfer.css',
})
export class Transfer {
  fromAccountId: number | null = null;
  toAccountId: number | null = null;
  amount: number | null = null;
  
  transferResponse: TransferResponse | null = null;
  errorMessage: string = '';
  showBackButton: boolean = false;
  transferCompleted: boolean = false;

  constructor(
    private service: Accountservice,
    private router: Router
  ) {}

  transfer(): void {
    if (!this.fromAccountId || !this.toAccountId || !this.amount || this.amount <= 0) {
      this.errorMessage = 'Please enter valid account IDs and amount';
      return;
    }

    this.service.transferMoney(this.fromAccountId, this.toAccountId, this.amount).subscribe(
      (data) => {
        this.transferResponse = data;
        this.errorMessage = '';
        this.transferCompleted = true;
        this.showBackButton = true;
      },
      (error) => {
        this.errorMessage = error.error?.failureReason || 'Transfer failed. Please try again.';
        this.transferResponse = null;
        this.transferCompleted = false;
      }
    );
  }

  navigate(): void {
    this.router.navigate(['']);
  }

  reset(): void {
    this.fromAccountId = null;
    this.toAccountId = null;
    this.amount = null;
    this.transferResponse = null;
    this.errorMessage = '';
    this.transferCompleted = false;
  }
}
