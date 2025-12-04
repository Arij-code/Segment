public static class Segment {
        private int extr1;
        private int extr2;
        public Segment(int extr1, int extr2) {
            this.extr1 = extr1;
            this.extr2 = extr2;
        }
        public int longueur() {
            return Math.abs(extr2 - extr1);
        }
        @Override
        public String toString() {
            return "Segment [" + extr1 + ", " + extr2 + "]";
        }
    }
///Test
public class EssaiSegment{
    public static void main(String[]args){
        Segment s=new Segment(4.5);
        System.Out.Println(s.toString());
         System.Out.Println("la longueur du segment est:"+s.longueur());
    }
}