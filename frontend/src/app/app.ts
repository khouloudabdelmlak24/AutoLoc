import { Component, OnInit, signal } from '@angular/core';

@Component({
  selector: 'app-root',
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App implements OnInit {
  vehicules = signal<any[]>([]);
  message = signal('');
  erreur = signal('');
  categories = ['BERLINE', 'CITADINE', 'SUV', 'UTILITAIRE'];
  statuts = ['DISPONIBLE', 'LOUE', 'MAINTENANCE'];

  ngOnInit() {
    this.charger();
  }

  async charger() {
    try {
      const reponse = await fetch('/api/vehicules');
      if (!reponse.ok) throw new Error();
      this.vehicules.set(await reponse.json());
      this.erreur.set('');
    } catch {
      this.erreur.set('Impossible de joindre le backend');
    }
  }

  async ajouter(event: Event) {
    event.preventDefault();
    const form = event.target as HTMLFormElement;
    const d = new FormData(form);
    const tarif = d.get('tarifJournalier');
    const vehicule = {
      marque: d.get('marque'),
      modele: d.get('modele'),
      immatriculation: d.get('immatriculation'),
      categorie: d.get('categorie'),
      statut: d.get('statut'),
      tarifJournalier: tarif ? Number(tarif) : null
    };
    try {
      const reponse = await fetch('/api/vehicules', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(vehicule)
      });
      if (!reponse.ok) throw new Error();
      form.reset();
      this.erreur.set('');
      this.message.set('Véhicule ajouté avec succès');
      await this.charger();
    } catch {
      this.message.set('');
      this.erreur.set('Ajout impossible (immatriculation déjà utilisée ?)');
    }
  }

  async supprimer(id: number) {
    try {
      const reponse = await fetch('/api/vehicules/' + id, { method: 'DELETE' });
      if (!reponse.ok) throw new Error();
      this.message.set('Véhicule supprimé');
      await this.charger();
    } catch {
      this.erreur.set('Suppression impossible');
    }
  }
}
