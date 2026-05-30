package com.example.Zartmann_SpringBoot.Service;

import com.example.Zartmann_SpringBoot.Modelo.*;
import com.example.Zartmann_SpringBoot.Repository.*;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RestauranteService {

    private ClienteRepository clienteRepository;
    private MeseroRepository   meseroRepository;
    private AlimentoRepository alimentoRepository;
    private PedidoRepository   pedidoRepository;

    // Carga datos iniciales de meseros y alimentos al arrancar
    @PostConstruct
    public void cargarDatos() {

        // Meseros
        Mesero m1 = new Mesero();
        m1.setNombre("Carlos");
        m1.setApellido("Torres");
        m1.setCedula("87654321");
        m1.setTelefono("2614009988");
        m1.setCorreo("carlos.torres@email.com");
        m1.setSalario(85000.00);
        m1.setHoraIngreso(LocalTime.of(9, 0));
        m1.setHoraSalida(LocalTime.of(17, 0));
        m1.setFechaVinculacion(LocalDate.of(2022, 3, 15));
        meseroRepository.save(m1);

        Mesero m2 = new Mesero();
        m2.setNombre("Laura");
        m2.setApellido("Martinez");
        m2.setCedula("11223344");
        m2.setTelefono("2614005566");
        m2.setCorreo("laura.martinez@email.com");
        m2.setSalario(90000.00);
        m2.setHoraIngreso(LocalTime.of(14, 0));
        m2.setHoraSalida(LocalTime.of(22, 0));
        m2.setFechaVinculacion(LocalDate.of(2021, 7, 1));
        meseroRepository.save(m2);

        // Alimentos
        Alimento a1 = new Alimento();
        a1.setNombre("Milanesa con papas");
        a1.setPrecio(3500.00);
        alimentoRepository.save(a1);

        Alimento a2 = new Alimento();
        a2.setNombre("Ensalada mixta");
        a2.setPrecio(1800.00);
        alimentoRepository.save(a2);

        Alimento a3 = new Alimento();
        a3.setNombre("Gaseosa 500ml");
        a3.setPrecio(900.00);
        alimentoRepository.save(a3);

        Alimento a4 = new Alimento();
        a4.setNombre("Pasta al pesto");
        a4.setPrecio(3200.00);
        alimentoRepository.save(a4);

        Alimento a5 = new Alimento();
        a5.setNombre("Agua mineral");
        a5.setPrecio(600.00);
        alimentoRepository.save(a5);
    }

    // Devuelve todos los meseros para el dropdown
    public List<Mesero> obtenerMeseros() {
        return meseroRepository.findAll();
    }

    // Devuelve todos los alimentos para los checkboxes
    public List<Alimento> obtenerAlimentos() {
        return alimentoRepository.findAll();
    }

    // Guarda el pedido con los datos del formulario y lo devuelve
    public Pedido guardarPedido(String nombre, String apellido, String cedula,
                                String telefono, String correo,
                                Long meseroId, List<Long> alimentoIds) {

        // Crear y guardar el cliente con los datos del formulario
        Cliente cliente = new Cliente();
        cliente.setNombre(nombre);
        cliente.setApellido(apellido);
        cliente.setCedula(cedula);
        cliente.setTelefono(telefono);
        cliente.setCorreo(correo);
        clienteRepository.save(cliente);

        // Buscar mesero y alimentos seleccionados
        Mesero mesero = meseroRepository.findById(meseroId).orElseThrow();
        List<Alimento> alimentos = alimentoRepository.findAllById(alimentoIds);

        // Calcular precio total
        double total = alimentos.stream()
                .mapToDouble(Alimento::getPrecio)
                .sum();

        // Crear y guardar el pedido
        Pedido pedido = new Pedido();
        pedido.setCliente(cliente);
        pedido.setMesero(mesero);
        pedido.setAlimentosAdquiridos(alimentos);
        pedido.setFechaPedido(LocalDate.now());
        pedido.setHoraPedido(LocalTime.now());
        pedido.setPrecioTotalPedido(total);
        pedido.setEstado(true);
        pedidoRepository.save(pedido);

        return pedido;
    }
}
