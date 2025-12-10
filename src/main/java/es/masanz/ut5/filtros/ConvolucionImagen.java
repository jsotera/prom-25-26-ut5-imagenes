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
            BufferedImage imagenOriginal = ImageIO.read(new File("entrada.png"));
            // El kernel o filtro SIEMPRE tiene que ser impar, por que crees?
            double[][] filtro = {
                    {1.0/121, 1.0/121, 1.0/121, 1.0/121, 1.0/121, 1.0/121, 1.0/121, 1.0/121, 1.0/121, 1.0/121, 1.0/121},
                    {1.0/121, 1.0/121, 1.0/121, 1.0/121, 1.0/121, 1.0/121, 1.0/121, 1.0/121, 1.0/121, 1.0/121, 1.0/121},
                    {1.0/121, 1.0/121, 1.0/121, 1.0/121, 1.0/121, 1.0/121, 1.0/121, 1.0/121, 1.0/121, 1.0/121, 1.0/121},
                    {1.0/121, 1.0/121, 1.0/121, 1.0/121, 1.0/121, 1.0/121, 1.0/121, 1.0/121, 1.0/121, 1.0/121, 1.0/121},
                    {1.0/121, 1.0/121, 1.0/121, 1.0/121, 1.0/121, 1.0/121, 1.0/121, 1.0/121, 1.0/121, 1.0/121, 1.0/121},
                    {1.0/121, 1.0/121, 1.0/121, 1.0/121, 1.0/121, 1.0/121, 1.0/121, 1.0/121, 1.0/121, 1.0/121, 1.0/121},
                    {1.0/121, 1.0/121, 1.0/121, 1.0/121, 1.0/121, 1.0/121, 1.0/121, 1.0/121, 1.0/121, 1.0/121, 1.0/121},
                    {1.0/121, 1.0/121, 1.0/121, 1.0/121, 1.0/121, 1.0/121, 1.0/121, 1.0/121, 1.0/121, 1.0/121, 1.0/121},
                    {1.0/121, 1.0/121, 1.0/121, 1.0/121, 1.0/121, 1.0/121, 1.0/121, 1.0/121, 1.0/121, 1.0/121, 1.0/121},
                    {1.0/121, 1.0/121, 1.0/121, 1.0/121, 1.0/121, 1.0/121, 1.0/121, 1.0/121, 1.0/121, 1.0/121, 1.0/121},
                    {1.0/121, 1.0/121, 1.0/121, 1.0/121, 1.0/121, 1.0/121, 1.0/121, 1.0/121, 1.0/121, 1.0/121, 1.0/121}
            };

            BufferedImage filtrada = aplicarConvolucion(imagenOriginal, filtro);
            // creamos la nueva imagen en disco
            ImageIO.write(filtrada, "png", new File("entrada_desenf_modificada.png"));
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
        int posFixelMedioFiltroCol = filtro[0].length / 2;
        int posFixelMedioFiltroFila = filtro.length / 2;
        for (int x = 0 + posFixelMedioFiltroCol; x < totalPixelesAncho - posFixelMedioFiltroCol; x++) {
            for (int y = 0 + posFixelMedioFiltroFila; y < totalPixelesAlto - posFixelMedioFiltroFila; y++) {
                double pixelAlrededorRojo = 0;
                double pixelAlrededorVerde = 0;
                double pixelAlrededorAzul = 0;
                for (int filaFiltro = 0; filaFiltro < filtro.length; filaFiltro++) {
                    for (int colFiltro = 0; colFiltro < filtro[0].length; colFiltro++) {
                        double numFiltro = filtro[filaFiltro][colFiltro];
                        int distanciaFilas = filaFiltro - posFixelMedioFiltroFila;
                        int distanciaCols = colFiltro - posFixelMedioFiltroCol;
                        Color pixelAlrededor = new Color(imagenOriginal.getRGB(x - distanciaCols, y - distanciaFilas));
                        pixelAlrededorRojo += pixelAlrededor.getRed() * numFiltro;
                        pixelAlrededorVerde += pixelAlrededor.getGreen() * numFiltro;
                        pixelAlrededorAzul += pixelAlrededor.getBlue() * numFiltro;

                    }
                }
                int r = (int)Math.max(0, Math.min(255, pixelAlrededorRojo));
                int g = (int)Math.max(0, Math.min(255, pixelAlrededorVerde));
                int b = (int)Math.max(0, Math.min(255, pixelAlrededorAzul));
                Color nuevoColor = new Color(r, g, b);
                imagenQueVamosAGenerar.setRGB(x, y, nuevoColor.getRGB());
            }
        }
        // listo, imagen manipulada y ya la podemos devolver
        return imagenQueVamosAGenerar;
    }
}
