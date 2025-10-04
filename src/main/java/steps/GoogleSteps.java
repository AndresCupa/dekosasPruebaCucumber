package steps;

import driver.SeleniumWebDriver;
import net.thucydides.core.annotations.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import pegesObjects.GooglePages;
import utils.Excel;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Map;

import static org.junit.Assert.assertEquals;

public class GoogleSteps {
    GooglePages localizadores = new GooglePages();

    public  void escribirTextos(By elemento, String texto){
        SeleniumWebDriver.driver.findElement(elemento).sendKeys(texto, Keys.ENTER);
    }
    public String obtenerLbl(By elemento){
        return SeleniumWebDriver.driver.findElement(elemento).getText();
    }
    public void validation(By elemento, String texto){
        assertEquals(obtenerLbl(elemento), texto);
    }
    public  void agregarCarrito(By elemento){
        SeleniumWebDriver.driver.findElement(elemento);
    }
    public void darClick(By elemento){
        SeleniumWebDriver.driver.findElement(elemento).click();
    }
    public void limpiarTexto(By elemento){
        SeleniumWebDriver.driver.findElement(elemento).clear();
    }
    private static ArrayList<Map<String, String>> leerExcel = new ArrayList<Map<String, String>>();

    /*@Step
    public void busqueda(){
        try {
            leerExcel = Excel.lecturaExcel("hojaProyecto.xlsx","hojaProyecto");
        }catch(IOException e){
            e.printStackTrace();
        }
        for (int i = 0 ; i < leerExcel.size() ; i++){
            escribirTextos(localizadores.getBarraBusquedaTxt(),leerExcel.get(i).get("Nombre Columna"));
            limpiarTexto(localizadores.getBarraBusquedaTxt());
        }
    }*/
    @Step
    public void busqueda(){
        try {
            leerExcel = Excel.lecturaExcel("hojaProyecto.xlsx","hojaProyecto");
        }catch(IOException e){
            e.printStackTrace();
        }
        escribirTextos(localizadores.getBarraBusquedaTxt(),leerExcel.get(0).get("Productos"));
        try {
            Thread.sleep(4000);
        }catch (InterruptedException e){
            e.printStackTrace();
        }
        darClick(localizadores.getNavidadPinchos());
        try {
            Thread.sleep(4000);
        }catch (InterruptedException e){
            e.printStackTrace();
        }
        validation(localizadores.getNombrePinchos(),"$29.665");
        try {
            Thread.sleep(4000);
        }catch (InterruptedException e){
            e.printStackTrace();
        }
        darClick(localizadores.getAgregarPinchoCarrito());
        try {
            Thread.sleep(4000);
        }catch (InterruptedException e){
            e.printStackTrace();
        }
        darClick(localizadores.getBtnHome());

        try {
            Thread.sleep(4000);
        }catch (InterruptedException e){
            e.printStackTrace();
        }

        escribirTextos(localizadores.getBarraBusquedaTxt(),leerExcel.get(1).get("Productos"));
        try {
            Thread.sleep(4000);
        }catch (InterruptedException e){
            e.printStackTrace();
        }
        darClick(localizadores.getMesaOvalada());
        try {
            Thread.sleep(4000);
        }catch (InterruptedException e){
            e.printStackTrace();
        }
        validation(localizadores.getNombreMueble(),"$314.010");
        try {
            Thread.sleep(4000);
        }catch (InterruptedException e){
            e.printStackTrace();
        }
        darClick(localizadores.getAgregarMesaCarrito());
        try {
            Thread.sleep(4000);
        }catch (InterruptedException e){
            e.printStackTrace();
        }
        darClick(localizadores.getBtnHome());

        try {
            Thread.sleep(4000);
        }catch (InterruptedException e){
            e.printStackTrace();
        }

        escribirTextos(localizadores.getBarraBusquedaTxt(),leerExcel.get(2).get("Productos"));
        try {
            Thread.sleep(4000);
        }catch (InterruptedException e){
            e.printStackTrace();
        }
        darClick(localizadores.getCocinaTfijera());
        try {
            Thread.sleep(4000);
        }catch (InterruptedException e){
            e.printStackTrace();
        }
        validation(localizadores.getNombreRaton(),"$29.900");
        try {
            Thread.sleep(4000);
        }catch (InterruptedException e){
            e.printStackTrace();
        }
        darClick(localizadores.getAgregarRatonCarrito());
        try {
            Thread.sleep(4000);
        }catch (InterruptedException e){
            e.printStackTrace();
        }
        darClick(localizadores.getBtnHome());
        //limpiarTexto(localizadores.getBarraBusquedaTxt());
    }

}
