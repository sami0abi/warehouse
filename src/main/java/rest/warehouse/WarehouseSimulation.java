package rest.warehouse;

import rest.model.Kategorie;
import rest.model.WarehouseData;
import rest.model.WarehouseInhalt;

import java.util.ArrayList;
import java.util.List;

public class WarehouseSimulation {
	
	private double getRandomDouble( int inMinimum, int inMaximum ) {

		double number = ( Math.random() * ( (inMaximum-inMinimum) + 1 )) + inMinimum; 
		double rounded = Math.round(number * 100.0) / 100.0; 
		return rounded;
		
	}

	private int getRandomInt( int inMinimum, int inMaximum ) {

		double number = ( Math.random() * ( (inMaximum-inMinimum) + 1 )) + inMinimum; 
		Long rounded = Math.round(number); 
		return rounded.intValue();

	}
	
	public WarehouseData getData( String inID ) {
		
		WarehouseData data = new WarehouseData();
		data.setWarehouseID( inID );
		data.setWarehouseName( "Linz Bahnhof" );

		//bsp Inhalt
		WarehouseInhalt eins = new WarehouseInhalt( 1001, "Apfel", Kategorie.LEBENSMITTEL, getRandomInt(10,100), "1kg" );
		WarehouseInhalt zwei = new WarehouseInhalt( 1002, "Banane", Kategorie.LEBENSMITTEL, getRandomInt(10,100), "2kg" );
		WarehouseInhalt drei = new WarehouseInhalt( 2001, "Cola", Kategorie.GETRAENKE, getRandomInt(20,200), "1Liter" );
		WarehouseInhalt vier = new WarehouseInhalt( 3001, "USB-Stick 64GB", Kategorie.TECHNIK, getRandomInt(5,50), "Stk" );
		WarehouseInhalt fünf = new WarehouseInhalt( 4001, "T-Shirt", Kategorie.KLEIDUNG, getRandomInt(10,100), "Stk" );
		WarehouseInhalt sechs = new WarehouseInhalt( 4002, "Hose", Kategorie.KLEIDUNG, getRandomInt(10,100), "Stk" );
		List<WarehouseInhalt> inhalt =new ArrayList<>();
		inhalt.addAll( List.of( eins, zwei, drei, vier, fünf, sechs ) );


		data.setInhalt(inhalt);

		return data;
		
	}

}
