package es.masanz.ut5.filtros;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.awt.Color;
import java.io.File;
import java.io.IOException;

public class ConvolucionImagen {

    public static void main(String[] args) {
        try {
            // cargamos en memoria la imagen entrada.png (sirven png, jpg y alguno mas)
            BufferedImage imagenOriginal = ImageIO.read(new File("pokeball.png"));
            // El kernel o filtro SIEMPRE tiene que ser impar, por que crees?
            double[][] filtro = {
                    {-1, -1, -1},
                    {-1,  8, -1},
                    {-1, -1, -1}
            };

            BufferedImage filtrada = aplicarConvolucion(imagenOriginal, filtro);
            // creamos la nueva imagen en disco
            ImageIO.write(filtrada, "png", new File("pokeball_modificada.png"));
            // mensaje de que hemos terminado
            System.out.println("Convolucion aplicada!");
        } catch (IOException e) {
            // si algo ha ido mal, entrara aqui y mostrara el error
            e.printStackTrace();
        }
    }

    // TODO: Modifica este metodo para que aplique el filtro/kernel facilitado
    //  ahora mismo genera una imagen negra y coge el primer pixel de la imagen facilitada y lo incluye
    public static BufferedImage aplicarConvolucion(BufferedImage imagenOriginal, double[][] filtro) {
        int totalPixelesAncho = imagenOriginal.getWidth();
        int totalPixelesAlto = imagenOriginal.getHeight();
        // Cargamos en memoria la imagen que vamos a crear
        BufferedImage imagenQueVamosAGenerar = new BufferedImage(
                totalPixelesAncho,
                totalPixelesAlto,
                BufferedImage.TYPE_INT_RGB
        );
        // Ejemplo de como obtener un pixel concreto de la imagen
        int pixelX = 0;
        int pixelY = 0;
        Color c = new Color(imagenOriginal.getRGB(pixelX, pixelY));
        // cogemos el valor de cada color en el pixel dado, tendra un valor de 0-255
        double pixelRojo = c.getRed();
        double pixelVerde = c.getGreen();
        double pixelAzul = c.getBlue();
        // Ahora podemos manipular el color del pixel cambiando esos valores, por ejemplo:
        pixelRojo = pixelRojo - 50;
        pixelVerde = pixelVerde + 100;
        pixelAzul = pixelAzul - 25;
        // Nos aseguramos de que no nos pasamos de los valores del 0 al 255
        int r = (int)Math.max(0, Math.min(255, pixelRojo));
        int g = (int)Math.max(0, Math.min(255, pixelVerde));
        int b = (int)Math.max(0, Math.min(255, pixelAzul));
        // Y ahora genero el pixel otra vez con los colores manipulados
        Color nuevoColor = new Color(r, g, b);
        // Y finalmente coloco ese pixel en la nueva imagen que estamos generando
        imagenQueVamosAGenerar.setRGB(pixelX, pixelY, nuevoColor.getRGB());
        // listo, imagen manipulada y ya la podemos devolver
        return imagenQueVamosAGenerar;
    }
}
