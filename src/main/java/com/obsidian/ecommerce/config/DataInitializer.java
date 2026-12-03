package com.obsidian.ecommerce.config;

import com.obsidian.ecommerce.model.Categoria;
import com.obsidian.ecommerce.model.Producto;
import com.obsidian.ecommerce.model.Usuario;
import com.obsidian.ecommerce.repository.CategoriaRepository;
import com.obsidian.ecommerce.repository.ProductoRepository;
import com.obsidian.ecommerce.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner cargarDatosIniciales(
            CategoriaRepository categoriaRepository,
            ProductoRepository productoRepository,
            UsuarioRepository usuarioRepository
    ) {
        return args -> {
            if (categoriaRepository.count() == 0) {
                Categoria colgantes = categoriaRepository.save(
                        new Categoria("Colgantes", "Dijes y colgantes de estilo gótico y rock"));
                Categoria cadenas = categoriaRepository.save(
                        new Categoria("Cadenas", "Cadenas de acero quirúrgico con terminación plata y dorado"));
                Categoria anillos = categoriaRepository.save(
                        new Categoria("Anillos", "Anillos macizos con piedras oscuras y grabados"));
                Categoria edicionLimitada = categoriaRepository.save(
                        new Categoria("Edición Limitada", "Sets exclusivos y piezas numeradas de stock reducido"));

                productoRepository.save(new Producto(
                        "Corazón de Cristal Carmesí",
                        "Dije de cristal rojo facetado con engarce gótico en aleación oscura.",
                        24500.00,
                        12,
                        "https://images.unsplash.com/photo-1599643478518-a784e5dc4c8f?auto=format&fit=crop&w=600&q=80",
                        colgantes
                ));
                productoRepository.save(new Producto(
                        "Cadena Eslabón Fino Dorado",
                        "Acero quirúrgico 316L con baño dorado, resistente al agua.",
                        18900.00,
                        25,
                        "https://images.unsplash.com/photo-1611591437281-460bfbe1220a?auto=format&fit=crop&w=600&q=80",
                        cadenas
                ));
                productoRepository.save(new Producto(
                        "Anillo Sello Ónix Negro",
                        "Acero macizo pulido a mano con piedra central negra mate.",
                        21000.00,
                        8,
                        "https://images.unsplash.com/photo-1605100804763-247f67b3557e?auto=format&fit=crop&w=600&q=80",
                        anillos
                ));
                productoRepository.save(new Producto(
                        "Set Eclipse Nocturno",
                        "Edición numerada de collar y anillo en acabado carbón. Stock reducido.",
                        49000.00,
                        2,
                        "https://images.unsplash.com/photo-1535632066927-ab7c9ab60908?auto=format&fit=crop&w=600&q=80",
                        edicionLimitada
                ));
            }

            if (usuarioRepository.count() == 0) {
                usuarioRepository.save(new Usuario("Cliente Demo Obsidian", "cliente@obsidian.com"));
            }
        };
    }
}
