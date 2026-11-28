package F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class MY3jR implements LNd998w {
    public final LNd998w[] aXYSYCVY;
    public final AAnYcst eLbhX59K;
    public final int eszJ2B0a;

    public MY3jR(int i10, LNd998w... lNd998wArr) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = lNd998wArr;
        this.eLbhX59K = new AAnYcst(i10);
    }

    @Override // F.LNd998w
    public StackTraceElement[] eszJ2B0a(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= this.eszJ2B0a) {
            return stackTraceElementArr;
        }
        StackTraceElement[] stackTraceElementArrEszJ2B0a = stackTraceElementArr;
        for (LNd998w lNd998w : this.aXYSYCVY) {
            if (stackTraceElementArrEszJ2B0a.length <= this.eszJ2B0a) {
                break;
            }
            stackTraceElementArrEszJ2B0a = lNd998w.eszJ2B0a(stackTraceElementArr);
        }
        return stackTraceElementArrEszJ2B0a.length > this.eszJ2B0a ? this.eLbhX59K.eszJ2B0a(stackTraceElementArrEszJ2B0a) : stackTraceElementArrEszJ2B0a;
    }
}
