package com.techstore.catalog.data.datasource

import com.techstore.catalog.data.model.Category
import com.techstore.catalog.data.model.Product

object FakeDataSource {

    val categories: MutableList<Category> = mutableListOf(
        Category(
            id = "cat_001",
            nombre = "Laptops",
            descripcion = "Computadoras portátiles para trabajo y gaming",
            icono = "laptop"
        ),
        Category(
            id = "cat_002",
            nombre = "Monitores",
            descripcion = "Pantallas de alta resolución y frecuencia de actualización",
            icono = "monitor"
        ),
        Category(
            id = "cat_003",
            nombre = "Periféricos",
            descripcion = "Teclados, mouses y accesorios de escritorio",
            icono = "keyboard"
        ),
        Category(
            id = "cat_004",
            nombre = "Audio",
            descripcion = "Audífonos, parlantes y equipos de sonido",
            icono = "headphones"
        ),
        Category(
            id = "cat_005",
            nombre = "Almacenamiento",
            descripcion = "Discos SSD, HDD y memorias USB",
            icono = "storage"
        )
    )

    val products: MutableList<Product> = mutableListOf(
        Product(
            id = "prod_001",
            nombre = "Laptop Gamer ROG Zephyrus",
            precio = 4599.99,
            descripcion = "Laptop gaming con RTX 4070, Ryzen 9 7945HX, 32GB RAM DDR5 y pantalla QHD 165Hz. Diseño ultradelgado con refrigeración líquida integrada.",
            imagenUrl = "https://compumarket.pe/fotos/producto_13748_lg.jpg",
            categoriaId = "cat_001"
        ),
        Product(
            id = "prod_002",
            nombre = "MacBook Pro M3 Max",
            precio = 6299.99,
            descripcion = "Potencia profesional con chip M3 Max, 36GB de memoria unificada, pantalla Liquid Retina XDR de 14 pulgadas y hasta 22 horas de batería.",
            imagenUrl = "https://mac-center.com.pe/cdn/shop/files/MacBook_Pro_16_in_M3_Pro_Max_Space_Black_PDP_Image_Position-1__COES_27859990-f705-4544-8296-3598e4996c27.jpg?v=1700483594&width=823",
            categoriaId = "cat_001"
        ),
        Product(
            id = "prod_003",
            nombre = "Monitor Curvo Samsung Odyssey G9",
            precio = 2199.99,
            descripcion = "Monitor gaming ultrawide 49\" con resolución DQHD, panel VA 1000R, 240Hz y 1ms. La experiencia inmersiva definitiva para gaming.",
            imagenUrl = "https://mesajil.com/wp-content/uploads/2026/02/128599.webp",
            categoriaId = "cat_002"
        ),
        Product(
            id = "prod_004",
            nombre = "Monitor LG UltraFine 4K",
            precio = 1299.99,
            descripcion = "Monitor profesional 27\" IPS 4K con calibración de fábrica, cobertura DCI-P3 del 98%, USB-C con carga de 96W y panel Nano IPS.",
            imagenUrl = "https://hiraoka.com.pe/media/catalog/product/u/l/ultrafine-27us500-desktopzoom-01.jpg?quality=85&bg-color=255,255,255&fit=bounds&height=560&width=700&canvas=700:560",
            categoriaId = "cat_002"
        ),
        Product(
            id = "prod_005",
            nombre = "Teclado Mecánico Keychron Q1 Pro",
            precio = 379.99,
            descripcion = "Teclado mecánico 75% con switches Gateron G Pro, cuerpo CNC de aluminio, RGB por tecla, modo inalámbrico y soporte QMK/VIA.",
            imagenUrl = "https://profesorsaitama.top/wp-content/uploads/2025/05/teclado-mecanico-Keychron-Q1-Pro-01.webp",
            categoriaId = "cat_003"
        ),
        Product(
            id = "prod_006",
            nombre = "Mouse Gamer Logitech G Pro X Superlight 2",
            precio = 279.99,
            descripcion = "Mouse gaming ultraligero de 60g con sensor HERO 2 de 32,000 DPI, hasta 95 horas de batería, conectividad Lightspeed y diseño ambidiestro.",
            imagenUrl = "https://promart.vteximg.com.br/arquivos/ids/7543955-1000-1000/image-497fe0a96a56422bbaa4dfb5c807a43e.jpg?v=638334643634070000",
            categoriaId = "cat_003"
        ),
        Product(
            id = "prod_007",
            nombre = "Audífonos Sony WH-1000XM5",
            precio = 699.99,
            descripcion = "Audífonos premium con cancelación de ruido líder en la industria, 30 horas de batería, carga rápida, sonido Hi-Res y micrófono con IA para llamadas.",
            imagenUrl = "https://media.falabella.com/falabellaPE/19036959_1/w=1500,h=1500,fit=cover",
            categoriaId = "cat_004"
        ),
        Product(
            id = "prod_008",
            nombre = "Audífonos Apple AirPods Pro 2",
            precio = 549.99,
            descripcion = "Experiencia de audio Apple con cancelación de ruido adaptativa, Audio Espacial personalizado, chip H2 y hasta 30 horas de reproducción con estuche.",
            imagenUrl = "https://casemotions.pe/wp-content/uploads/2026/01/APDS2USBC_00.jpg",
            categoriaId = "cat_004"
        ),
        Product(
            id = "prod_009",
            nombre = "SSD Samsung 990 Pro 2TB",
            precio = 319.99,
            descripcion = "SSD NVMe PCIe 4.0 con velocidades de lectura de 7,450 MB/s y escritura de 6,900 MB/s. Ideal para gaming, edición de video 4K y cargas de trabajo profesionales.",
            imagenUrl = "https://amsadigitalstore.com.pe/assets/media/producto/1695-3.png",
            categoriaId = "cat_005"
        ),
        Product(
            id = "prod_010",
            nombre = "Hub USB-C Anker 13-en-1",
            precio = 129.99,
            descripcion = "Hub multifunción con 2x HDMI 4K, USB-A 3.0, USB-C PD 100W, lector de tarjetas SD/microSD, Ethernet Gigabit y audio 3.5mm.",
            imagenUrl = "https://cdn.shopify.com/s/files/1/0493/9834/9974/files/A83921A1_Rich_image_TD02_EN_V2.jpg?v=1764735579",
            categoriaId = "cat_003"
        )
    )
}
