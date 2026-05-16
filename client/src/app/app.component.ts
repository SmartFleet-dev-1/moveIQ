import { Component } from '@angular/core';
import { AuthService } from '../services/auth.service';
import { Router } from '@angular/router';

@Component({
  selector: 'app-root',
  templateUrl: './app.component.html',
  styleUrls: ['./app.component.scss']
})
export class AppComponent {

<<<<<<< HEAD
     //Add the required code here!
}
=======
  title = 'SmartFleet Pro';

  constructor(
    public authService: AuthService,
    private router: Router
  ) { }

  get role(): string | null {
    return this.authService.getRole();
  }

  logout(): void {
    const confirmLogout = confirm('Are you sure you want to logout?');
    if (confirmLogout) {
      this.authService.logout();
      this.router.navigate(['/login']);
    }
  }
}
>>>>>>> 25adc7e... Complete
