public class Ticket {
private int id;
private String level;
private String desc;

Ticket(int id, String level, String desc){
    this.id=id;
    this.level=level;
    this.desc=desc;
}

@Override
public String toString(){
    return "id: "+this.id+" level: "+this.level+" Descripcion: "+this.desc;

}
public String getLevel(){
    return this.level;
}
public String getDesc(){
    return this.desc;
}
}
