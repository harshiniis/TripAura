import java.io.File;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.io.IOException;
import java.io.Serializable;
import java.util.List;
import java.util.ArrayList;
public class FileRepository{
	private final File myFile = new File("description.dat");
	public void save(List<TripAura> desc){
		try{
			FileOutputStream fos = new FileOutputStream(myFile);
			ObjectOutputStream oos = new ObjectOutputStream(fos);
			oos.writeObject(desc);
			oos.close();
			fos.close();
		}catch(IOException ioe){}
	}
	public List<TripAura> load(){
         if(!myFile.exists()){
		    return new ArrayList<>();
		}
		try{
			FileInputStream fis = new FileInputStream(myFile);
			ObjectInputStream ois = new ObjectInputStream(fis);
			List<TripAura> fetched = (List<TripAura>)ois.readObject();
			ois.close();
			fis.close();
			return fetched;
		}catch(IOException | ClassNotFoundException e){
			System.out.println("Enter loading data:"+e.getMessage());
			return new ArrayList<TripAura>(); 
		}
                         // if there is no existing list in the file
	}
}