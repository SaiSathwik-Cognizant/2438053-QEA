import { Component, signal } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { UpperCasePipe } from '@angular/common';

@Component({
  selector: 'app-root',
  imports: [RouterOutlet,
    UpperCasePipe
  ],
   template: `
    Good {{ timeOfDay }} {{ firstName | uppercase }}
  `,
  
})
export class App {
    timeOfDay: string = 'morning';
  firstName: string = 'sathwik';
}
