public class TallerdeLogicaB {
    
    public static void main(String[] args){

        double d1= 35.0, d2 = 72.0, d3 = 53.0;
        double t1= 0.7, t2=1.6, t3=1.1;
        double l1=4.4, l2= 9.0, l3=6.2; 
        double preciolitro=1.42;
        double masaCargaKg = 1450;
        double largo=2.2, ancho =1.3, alto =1.0;
        double p1=3.2, p2=3.8, p3=2.7;   // las suma para el peaje el resultado me dio 9.70 
        double desprecPorKm=0.085;
        double volCamionM3=12.0;
        double fco2=2.64;
        double galPorlitro= 0.264172;
        double vmin=30, vmáx= 90;     
        double va=40, vb=80;
        double ca= 0.05, cb = 0.09;
        double a=-0.0009, b=0.09,c=3.8;
        double w1=0.25,w2=0.25,w3=0.25, w4=0.25;

        
        double v1= d1/t1, v2= d2/t2, v3=d3/t3;
        double vprom=(d1*v1+d2*v2+d3*v3)/(d1+d2+d3);
        double Kml1 = d1/l1, kml2  =d2/l2, kml3 = d3/l3;
        double kmltotal=(d1+d2+d3)/(l1+l2+l3);


        double costoComb=(l1+l2+l3)*preciolitro; 
        double deprec=(d1+d2+d3)*desprecPorKm;
        double peajes= p1+p2+p3;
        double costoDirecto=costoComb+deprec+peajes;
        double costoPorKm= costoDirecto/(d1+d2+d3);


        double volumenM3= largo*ancho*alto;
        double densidad=masaCargaKg/volumenM3; // El la decidad el resultado que me dio a realizar la operacion es 506.99 kg/m^3 
        double ocupacion=volumenM3/volCamionM3;

        double CO2total= (l1+l2+l3)*fco2;
        double CO2porkm= (CO2total)/(d1+d2+d3);

        double vprom_mps=(vprom*1000)/3600;
        double galTot = (l1+l2+l3)*galPorlitro;
        double vnorm=(vprom-vmin)/(vmáx-vmin);

        double vmedia=(v1+v2+v3)/3;
        double o = Math.sqrt((Math.pow(v1-vmedia,2)+ Math.pow(v2-vmedia,2)+ Math.pow(v3-vmedia, 2))/3.0);
        double vpond_t=(t1*v1+t2*v2+t3*v3)/(t1+t2+t3);

        double C_vprom= ca+(cb-ca)*(vprom-va)/(vb-va);
        double C_mant= C_vprom *(d1+d2+d3);

        double kmlModelo=a*Math.pow(vprom,2)+b*vprom+c;
        double litrosModelo= (d1+d2+d3)/ kmlModelo;

        double score = w1*(1/costoPorKm)+w2*kmltotal+w3*(1/CO2porkm)+w4*(1/(1+o));


        System.out.printf("v1=%.2f, v2=%.2f, v3=%.2f, vprom=%.2f km/h = %.3f m/s%n", v1,v2,v3,vprom , vprom_mps);
        System.out.printf("kml1=%.2f, kml2=%.2f, kmltotal=%.3f%n", Kml1 ,kml2,kmltotal);
        System.out.printf("El valor de kml3 es: %.3f%n", kml3);
        System.out.printf("Comb=%.3f, Dep=%.3f, Peajes=%.2f, Directo=%.3f, /km=%.3f%n", costoComb,deprec,peajes,costoDirecto,costoPorKm);
        System.out.printf("Volumen=%.3f m3, Densidad=%.2f kg/m3, Ocupacion=%.3f%n", volumenM3,densidad,ocupacion);
        System.out.printf("CO2 Total=%.3f kg, CO2/km=%.3f kg/km, galTot=%.4f%n", CO2total,CO2porkm,galTot);
        System.out.printf("vmedia=%.3f, vpond_t=%.3f, o=%.3f, vnorm=%.3f%n", vmedia,vpond_t,o,vnorm);
        System.out.printf("c(vprom)=%.5f, costoMant=%.3f, kmlModelo=%.3f, LitrosModelo=%.3f%n",C_vprom,C_mant,kmlModelo,litrosModelo);
        System.out.printf("Score=%.4f%n", score);




    }
}
