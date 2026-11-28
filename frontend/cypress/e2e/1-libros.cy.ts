describe('Flujo 1: registrar un libro y verlo en la lista', () => {
  it('registra el libro y aparece en el catálogo', () => {
    const isbn = `978-${Date.now()}`;

    cy.visit('/libros');
    cy.get('[data-cy=isbn]').type(isbn);
    cy.get('[data-cy=titulo]').type('Pruebas de Software');
    cy.get('[data-cy=autor]').type('Equipo QA');
    cy.get('[data-cy=ejemplares]').clear().type('2');
    cy.get('[data-cy=registrar]').click();

    cy.get('[data-cy=mensaje]').should('contain', 'Libro registrado');
    cy.contains('[data-cy=fila-libro]', isbn).should('contain', 'DISPONIBLE');
  });
});
