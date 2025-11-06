package model;

import java.util.Objects;

public class JobCustom {

    private final int id;

    public JobCustom(int id){
        this.id = id;
    }

    public int id(){
        return id;
    }

    @Override
    public String toString() {
        return "JobCustom{"
            + id
            + "}";
    }

    @Override
    public boolean equals(Object obj) {
        if(!obj.getClass().equals(getClass())){
            return false;
        }
        JobCustom other = (JobCustom) obj;
        return Objects.equals(other.id, this.id);
    }
   
}
