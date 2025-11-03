/* A PriceUpdate é uma ação que, quando executada,
 aplica um aumento de 10% no preço de qualquer objeto Product que lhe for passado. */

package util;

import java.util.function.Consumer;

import entities.Product;

// Ação/Efeito Colateral (Para fazer algo com o objeto) - implementação funcional Consumer
public class PriceUpdate implements Consumer<Product> {

    @Override
    public void accept(Product p) {
        p.setPrice(p.getPrice() * 1.1);
    }
}