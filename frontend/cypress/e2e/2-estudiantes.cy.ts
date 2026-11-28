describe('Flujo 2: registrar un estudiante', () => {
  it('lo registra con estado ACTIVO', () => {
    const dni = String(Date.now()).slice(-8);

    cy.request('POST', 'http://localhost:8080/api/estudiantes', { dni, nombre: 'Ana Torres' })
      .then(respuesta => {
        expect(respuesta.status).to.eq(201);
        expect(respuesta.body.dni).to.eq(dni);
        expect(respuesta.body.estado).to.eq('ACTIVO');
      });
  });
});
