import { Component, OnInit, signal } from '@angular/core';

@Component({
  selector: 'app-root',
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App implements OnInit {
  vehicules = signal<any[]>([]);
  erreur = signal('');

  async ngOnInit() {
    try {
      const reponse = await fetch('/api/vehicules');
      if (!reponse.ok) throw new Error('Erreur ' + reponse.status);
      this.vehicules.set(await reponse.json());
    } catch (e) {
      this.erreur.set('Impossible de joindre le backend');
    }
  }
}
