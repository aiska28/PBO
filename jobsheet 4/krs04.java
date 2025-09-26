import java.util.ArrayList;

public class krs04 {
    private int semester;
    private ArrayList<mataKuliah04> mataKuliahList;

    public krs04(int semester) {
        this.semester = semester;
        this.mataKuliahList = new ArrayList<>();
    }

    public int getSemester() { 
        return semester; 
    }

    public void setSemester(int s) {
        this.semester = s; 
    }

    public void tambahMataKuliah(mataKuliah04 mk) {
        if (mataKuliahList.size() < 9) {
            mataKuliahList.add(mk);
        } else {
            System.out.println("Mata kuliah sudah maksimal 9!");
        }
    }

    public ArrayList<mataKuliah04> getDaftarMataKuliah() { 
        return mataKuliahList; 
    }

    public String getInfo() {
        String result = "Semester " + semester + "\n";
        for (mataKuliah04 mk : mataKuliahList) {
            result += "   - " + mk.getInfo() + "\n";
        }
        return result;
    }
}