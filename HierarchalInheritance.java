class Software {
    String name;
    String version;

    void open() {
        System.out.println(name + " is opening...");
    }

    void close() {
        System.out.println(name + " is closing...");
    }

    void save() {
        System.out.println("Saving in " + name);
    }

    void undo() {
        System.out.println("Undo action in " + name);
    }

    void redo() {
        System.out.println("Redo action in " + name);
    }

    void getInfo() {
        System.out.println("Software: " + name + ", Version: " + version);
    }
}

class MSPaint extends Software{
    void open() {
        System.out.println("MSPaint is initializing drawing tools...");
    }

    void close() {
        System.out.println("MSPaint is cleaning up canvas and closing.");
    }

    void fillColor(String color) {
        System.out.println("Filling " + color + " color in MS Paint.");
    }
	
	void drawShape(String shape) {
		System.out.println("Drawing a " + shape);
	}

	void chooseColor(String color) {
		System.out.println("Color set to " + color);
	}

	void resizeCanvas(int width, int height) {
		System.out.println("Canvas resized to " + width + "x" + height);
	}

}
class Notepad extends Software{
    void open() {
        System.out.println("Notepad is opening a blank text editor...");
    }

    void close() {
        System.out.println("Notepad is closing after saving changes.");
    }

    void saveFile() {
        System.out.println("Saving file in Notepad.");
    }
	
	void writeText(String text) {
		System.out.println("Writing: " + text);
	}

	void findText(String keyword) {
		System.out.println("Searching for: " + keyword);
	}

	void changeFont(String font) {
		System.out.println("Font changed to " + font);
	}

}
public class HierarchalInheritance{
	public static void main(String args[]){
		MSPaint mspaint = new MSPaint();
		mspaint.name = "MS Paint";
		mspaint.version = "1.0";
		mspaint.getInfo();
		mspaint.open();
		mspaint.fillColor("Red");
		mspaint.drawShape("Circle");
		mspaint.chooseColor("Black");
		mspaint.resizeCanvas(10,20);
		mspaint.undo();
		mspaint.redo();
		mspaint.save();
		mspaint.close();
		
		System.out.println("_________________________________________");
		
		Notepad notepad = new Notepad();
		notepad.name = "Notepad++";
		notepad.version = "2.0";
		notepad.getInfo();
		notepad.open();
		notepad.writeText("We are studying hierarchal inheritance");
		notepad.findText("studying");
		notepad.changeFont("TimesNewRoman");
		notepad.undo();
		notepad.redo();
		notepad.saveFile();
		notepad.close();
	}
}