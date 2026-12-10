package poo.backtracking;
import java.util.*;

class Indici{
	private int i;
	private int j;
	public Indici(int i,int j) {
		this.i=i;
		this.j=j;
	}
	public int getI() {
		return i;
	}
	public int getJ() {
		return j;
	}
	@Override
	public boolean equals(Object o) {
		if(o==this) return true;
		if(!(o instanceof Indici)) return false;
		Indici ind=(Indici)o;
		return ind.i==i && ind.j==j;
	}
	@Override
	public String toString() {
		return "<"+i+","+j+">";
	}
}

public class Sudoku extends Backtracking<Indici,Integer> {
	private int[][] sk;
	private int cnt;
	ArrayList<Indici> giaOccupati;
	public Sudoku() {
		sk=new int[9][9];
		for(int i=0;i<sk.length;i++)
			for(int j=0;j<sk[0].length;j++)
				sk[i][j]=0;
		cnt=0;
		giaOccupati=new ArrayList<>();
	}
	public void imposta(int i, int j, int v) {
		
		if(v>0 && v<10 && controllaPos(i,j,v) && controllaQuadratino(i,j,v)) {
			sk[i][j]=v;
			giaOccupati.add(new Indici(i,j));
			cnt++;
		}
		else
			System.out.println("Non impostato "+i+"-"+j+" val:"+v);
	}
	private boolean controllaPos(int i,int j,int val) {
		if(i>9 && j>9) throw new IndexOutOfBoundsException();
		return controllaRiga(i,val) && controllaColonna(j,val);
	}
	private boolean controllaQuadratino(int r,int c,int val) {
		if(r>9 && c>9) throw new IndexOutOfBoundsException();
		if (sk[r][c]!=0) return false;
		r=r/3;
		c=c/3;
		for(int i=r*3;i<r*3+3;i++)
			for(int j=c*3;j<c*3+3;j++)
				if(sk[i][j]==val)
					return false;
		return true;
	}
	private boolean controllaRiga(int i,int val) {
		for(int j=0;j<sk[i].length;j++)
			if(sk[i][j]==val)
				return false;
		return true;
	}
	private boolean controllaColonna(int j,int val) {
		for(int i=0;i<sk.length;i++)
			if(sk[i][j]==val)
				return false;
		return true;
	}
	@Override
	public String toString() {
		StringBuilder ret=new StringBuilder("[");
		for(int i=0;i<sk.length;i++)
			if(i==sk.length-1)
				ret.append(Arrays.toString(sk[i]));
			else
				ret.append(Arrays.toString(sk[i])+"\n");
		ret.append("]");
		return ret.toString();
	}
	@Override
	protected boolean assegnabile(Indici p, Integer s) {
		int i=p.getI();
		int j=p.getJ();
		if(controllaPos(i,j,s) && controllaQuadratino(i,j,s))
			return true;
		return false;
	}
	@Override
	protected void assegna(Indici ps, Integer s) {
		sk[ps.getI()][ps.getJ()]=s;
		cnt++;
	}
	@Override
	protected void deassegna(Indici ps, Integer s) {
		sk[ps.getI()][ps.getJ()]=0;
		cnt--;
	}
	@Override
	protected void scriviSoluzione() {
		System.out.println("Soluzione:");
		System.out.println(toString());
	}
	@Override
	protected boolean esisteSoluzione() {
		return sk.length*sk.length==cnt;
	}
	@Override
	protected boolean ultimaSoluzione() {
		return esisteSoluzione();
	}
	private boolean occupato(int i,int j) {
		for(int cnt=0;cnt<giaOccupati.size();cnt++)
			if(giaOccupati.get(cnt).getI()==i && giaOccupati.get(cnt).getJ()==j)
				return true;
		return false;
	}
	@Override
	protected Indici prossimoPuntoDiScelta(Indici p) {
		int i=p.getI();
		int j=p.getJ();
		if(j==8) {
			i++;
			j=0;
		}else
			j++;
		while(occupato(i,j))
			if(j==8) {
				i++;
				j=0;
			}else
				j++;
		return new Indici(i,j);
	}
	@Override
	protected boolean esisteProssimoPuntoDiScelta(Indici p) {
		int i=p.getI();
		int j=p.getJ();
		if(i==8 && j==8)
				return false;
		return true;
	}
	@Override
	protected Collection<Integer> scelte(Indici p) {
		ArrayList<Integer> ret=new ArrayList<>();
		if (p.getI()>8 && p.getJ()>8) return ret; //return null;
		for(int i=1;i<10;i++)
			ret.add(i);
		return ret;
	}
	public final void risolvi() {//Utilizzabile anche fuori dal package
		int i=0;
		int j=0;
		Indici in=new Indici(0,0);
		while(occupato(i,j)) {
			if(j==8) {
				i++;
				j=0;
			}else
				j++;
			in=new Indici(i,j);
			}
		this.risolvi(in);
	}
	public static void main(String[] args) {
		Sudoku sk=new Sudoku();
		sk.imposta(0, 0, 4);
		sk.imposta(0, 3, 1);
		sk.imposta(1, 7, 5);
		sk.imposta(2, 1, 7);
		sk.imposta(2, 4, 4);
		sk.imposta(2, 6, 3);
		sk.imposta(2, 7, 6);
		sk.imposta(3, 1, 2);
		sk.imposta(3, 8, 1);
		sk.imposta(4, 4, 3);
		sk.imposta(4, 8, 5);
		sk.imposta(5, 2, 6);
		sk.imposta(5, 3, 8);
		sk.imposta(5, 6, 2);
		sk.imposta(5, 7, 3);
		sk.imposta(6, 2, 8);
		sk.imposta(6, 5, 9);
		sk.imposta(7, 8, 2);
		sk.imposta(8, 1, 6);
		sk.imposta(8, 4, 1);
		sk.imposta(8, 6, 7);
		sk.imposta(8, 7, 4);
		System.out.println(sk);
		sk.risolvi();
	}
}
