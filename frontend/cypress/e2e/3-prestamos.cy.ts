describe('Flujo 3: prestar un libro y ver bajar sus ejemplares', () => {
  it('baja un ejemplar al registrar el préstamo', () => {
    const marca = Date.now();
    const isbn = `978-${marca}`;
    const api = 'http://localhost:8080/api';

    // Datos propios del flujo: un estudiante y un libro con 3 ejemplares
    cy.request('POST', `${api}/estudiantes`, { dni: String(marca).slice(-8), nombre: 'Luis Ramos' })
      .its('body.id').as('estudianteId');
    cy.request('POST', `${api}/libros`, { isbn, titulo: 'Cypress', autor: 'QA', ejemplaresDisponibles: 3 })
      .its('body.id').as('libroId');

    cy.visit('/prestamos');
    cy.get('@estudianteId').then(id => cy.get('[data-cy=estudianteId]').clear().type(String(id)));
    cy.get('@libroId').then(id => cy.get('[data-cy=libroId]').clear().type(String(id)));
    cy.get('[data-cy=registrar-prestamo]').click();
    cy.get('[data-cy=resultado]').should('contain', 'Préstamo registrado');

    cy.visit('/libros');
    cy.contains('[data-cy=fila-libro]', isbn)
      .find('[data-cy=celda-ejemplares]')
      .should('have.text', '2');
  });
});
