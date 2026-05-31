package com.example.Zartmann_SpringBoot.Service;

import com.example.Zartmann_SpringBoot.Dto.AlimentoDto;
import com.example.Zartmann_SpringBoot.Dto.ClientePedidoDto;
import com.example.Zartmann_SpringBoot.Dto.CrearPedidoDto;
import com.example.Zartmann_SpringBoot.Dto.MeseroDto;
import com.example.Zartmann_SpringBoot.Dto.PedidoDetalleDto;
import com.example.Zartmann_SpringBoot.Modelo.Alimento;
import com.example.Zartmann_SpringBoot.Modelo.Cliente;
import com.example.Zartmann_SpringBoot.Modelo.Mesero;
import com.example.Zartmann_SpringBoot.Modelo.Pedido;
import com.example.Zartmann_SpringBoot.Repositorio.AlimentoRepositorio;
import com.example.Zartmann_SpringBoot.Repositorio.ClienteRepositorio;
import com.example.Zartmann_SpringBoot.Repositorio.MeseroRepositorio;
import com.example.Zartmann_SpringBoot.Repositorio.PedidoRepositorio;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RestauranteService {

    private final ClienteRepositorio clienteRepositorio;
    private final MeseroRepositorio meseroRepositorio;
    private final AlimentoRepositorio alimentoRepositorio;
    private final PedidoRepositorio pedidoRepositorio;

    @PostConstruct
    public void cargarDatosIniciales() {
        if (meseroRepositorio.count() == 0) {
            meseroRepositorio.save(Mesero.builder()
                    .nombre("Carlos")
                    .apellido("Torres")
                    .dni("30648244")
                    .salario(480000)
                    .horaIngreso(LocalTime.of(8, 0))
                    .build());

            meseroRepositorio.save(Mesero.builder()
                    .nombre("Laura")
                    .apellido("Martinez")
                    .dni("43685294")
                    .salario(520000)
                    .horaIngreso(LocalTime.of(14, 0))
                    .build());

            meseroRepositorio.save(Mesero.builder()
                    .nombre("Javier")
                    .apellido("Rojas")
                    .dni("32917346")
                    .salario(500000)
                    .horaIngreso(LocalTime.of(18, 0))
                    .build());
        }

        if (alimentoRepositorio.count() == 0) {
            alimentoRepositorio.save(new Alimento(null, "Milanesa con papas", 6200));
            alimentoRepositorio.save(new Alimento(null, "Ravioles con salsa", 5900));
            alimentoRepositorio.save(new Alimento(null, "Ensalada mixta", 2800));
            alimentoRepositorio.save(new Alimento(null, "Empanadas", 3200));
            alimentoRepositorio.save(new Alimento(null, "Gaseosa 500 ml", 1600));
            alimentoRepositorio.save(new Alimento(null, "Agua mineral", 1200));
            alimentoRepositorio.save(new Alimento(null, "Flan casero", 2300));
            alimentoRepositorio.save(new Alimento(null, "Cafe", 1100));
            alimentoRepositorio.save(new Alimento(null, "Hamburguesa completa", 5400));
            alimentoRepositorio.save(new Alimento(null, "Pizza muzzarella", 4800));
            alimentoRepositorio.save(new Alimento(null, "Lomo especial", 6800));
            alimentoRepositorio.save(new Alimento(null, "Tarta de verdura", 3500));
            alimentoRepositorio.save(new Alimento(null, "Helado", 2600));
        }
    }

    public List<MeseroDto> obtenerMeseros() {
        return meseroRepositorio.findAll()
                .stream()
                .map(mesero -> new MeseroDto(
                        mesero.getId(),
                        mesero.getNombre(),
                        mesero.getApellido(),
                        mesero.getSalario(),
                        mesero.getHoraIngreso()))
                .toList();
    }

    public List<AlimentoDto> obtenerAlimentos() {
        return alimentoRepositorio.findAll()
                .stream()
                .map(alimento -> new AlimentoDto(
                        alimento.getId(),
                        alimento.getNombre(),
                        alimento.getPrecio()))
                .toList();
    }

    @Transactional
    public PedidoDetalleDto crearPedido(CrearPedidoDto crearPedidoDto) {
        Mesero mesero = meseroRepositorio.findById(crearPedidoDto.getMeseroId())
                .orElseThrow(() -> new IllegalArgumentException("No existe el mesero"));

        List<Alimento> alimentos = alimentoRepositorio.findAllById(crearPedidoDto.getAlimentosIds());

        if (alimentos.size() != crearPedidoDto.getAlimentosIds().size()) {
            throw new IllegalArgumentException("Uno o mas alimentos no existen");
        }

        ClientePedidoDto clienteDto = crearPedidoDto.getCliente();
        Cliente cliente = Cliente.builder()
                .nombre("Cliente")
                .apellido(clienteDto.getApellido().trim())
                .dni(clienteDto.getDni().trim())
                .build();

        clienteRepositorio.save(cliente);

        double total = alimentos.stream()
                .mapToDouble(Alimento::getPrecio)
                .sum();

        Pedido pedido = new Pedido();
        pedido.setCliente(cliente);
        pedido.setMesero(mesero);
        pedido.setAlimentosAdquiridos(alimentos);
        pedido.setFechaPedido(LocalDate.now());
        pedido.setHoraPedido(LocalTime.now());
        pedido.setPrecioTotalPedido(total);
        pedido.setEstado(true);

        return convertirADetalle(pedidoRepositorio.save(pedido));
    }

    @Transactional(readOnly = true)
    public PedidoDetalleDto obtenerDetallePedido(Long id) {
        Pedido pedido = pedidoRepositorio.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("No existe el pedido"));

        return convertirADetalle(pedido);
    }

    private PedidoDetalleDto convertirADetalle(Pedido pedido) {
        Mesero mesero = pedido.getMesero();
        Cliente cliente = pedido.getCliente();

        return new PedidoDetalleDto(
                pedido.getId(),
                pedido.getFechaPedido(),
                pedido.getPrecioTotalPedido(),
                new MeseroDto(
                        mesero.getId(),
                        mesero.getNombre(),
                        mesero.getApellido(),
                        mesero.getSalario(),
                        mesero.getHoraIngreso()),
                new ClientePedidoDto(cliente.getDni(), cliente.getApellido()),
                pedido.getAlimentosAdquiridos()
                        .stream()
                        .map(Alimento::getNombre)
                        .toList());
    }
}
