package pegesObjects;

import org.openqa.selenium.By;

public class GooglePages {
    private By barraBusquedaTxt = By.xpath("//input[@id='search']");
    private By btnLupa = By.xpath("//button[@class='amsearch-loupe']");
    private By navidadPinchos = By.xpath("//img[@src='https://dekosas.com/co/pub/media/catalog/product/cache/342981191b6a440aec3207ef7f21dd6d/7/7/7707333505860_5_1.jpg']");
    private By agregarPinchoCarrito = By.xpath("//button[@class='action primary tocart']");
    private By mesaOvalada = By.xpath("//img[@alt=' Mesa De Centro Ovalada Amaretto Victory - DKO Design SAS ']");
    private By agregarMesaCarrito = By.xpath("//button[@class='action primary tocart']");
    private By cocinaTfijera = By.xpath("//img[@alt='Tijera Inoxidable Cocina Multiusos New Line - ILKO']");
    private By agregarRatonCarrito = By.xpath("//button[@class='action primary tocart']");

    private By btnHome = By.xpath("//img[@alt='DEKOSAS']");

    private By nombrePinchos = By.xpath("//span[contains(text(),'$29.665')]");
    private By nombreMueble = By.xpath("//span[contains(text(),'$314.010')]");
    private By nombreRaton = By.xpath("//span[contains(text(),'$29.900')]");

    public By getCocinaTfijera() {
        return cocinaTfijera;
    }

    public By getNombrePinchos() {
        return nombrePinchos;
    }

    public By getMesaOvalada() {
        return mesaOvalada;
    }

    public By getNombreMueble() {
        return nombreMueble;
    }

    public By getBtnHome() {
        return btnHome;
    }

    public By getNombreRaton() {
        return nombreRaton;
    }

    public By getBarraBusquedaTxt() {
        return barraBusquedaTxt;
    }
    public By getBtnLupa() {
        return btnLupa;
    }
    public By getNavidadPinchos() {
        return navidadPinchos;
    }

    public By getAgregarPinchoCarrito() {
        return agregarPinchoCarrito;
    }

    public By getAgregarMesaCarrito() {
        return agregarMesaCarrito;
    }

    public By getAgregarRatonCarrito() {
        return agregarRatonCarrito;
    }
}
