package ui8rywy;

import android.os.Handler;
import com.facebook.GraphRequest;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RkdvoZ extends AbstractList {
    public String fdmP9GD;
    public final String gmzPK;
    public Handler njNibPNp;
    public int vo5p9AUA;
    public List xINpNt2d;
    public List zYD7SXW6;
    public static final AAnYcst vskcqLTQ = new AAnYcst(null);
    public static final AtomicInteger pz7TsV = new AtomicInteger();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public interface MY3jR {
        void eszJ2B0a(RkdvoZ rkdvoZ);
    }

    public RkdvoZ(Collection requests) {
        Intrinsics.checkNotNullParameter(requests, "requests");
        this.gmzPK = String.valueOf(Integer.valueOf(pz7TsV.incrementAndGet()));
        this.xINpNt2d = new ArrayList();
        this.zYD7SXW6 = new ArrayList(requests);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: aNB31q, reason: merged with bridge method [inline-methods] */
    public GraphRequest set(int i10, GraphRequest element) {
        Intrinsics.checkNotNullParameter(element, "element");
        return (GraphRequest) this.zYD7SXW6.set(i10, element);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public void add(int i10, GraphRequest element) {
        Intrinsics.checkNotNullParameter(element, "element");
        this.zYD7SXW6.add(i10, element);
    }

    public final Handler c1pvtY() {
        return this.njNibPNp;
    }

    public /* bridge */ int ceTXybVl(GraphRequest graphRequest) {
        return super.indexOf(graphRequest);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        this.zYD7SXW6.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj == null ? true : obj instanceof GraphRequest) {
            return ivfTYNl((GraphRequest) obj);
        }
        return false;
    }

    public /* bridge */ int d3penA(GraphRequest graphRequest) {
        return super.lastIndexOf(graphRequest);
    }

    public final List dUI84() {
        return qLLw0g();
    }

    public final List eImdmIyv() {
        return this.xINpNt2d;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
    public boolean add(GraphRequest element) {
        Intrinsics.checkNotNullParameter(element, "element");
        return this.zYD7SXW6.add(element);
    }

    public final int egsKh() {
        return this.vo5p9AUA;
    }

    public final void fIz14cTt(Handler handler) {
        this.njNibPNp = handler;
    }

    public int fk0tr() {
        return this.zYD7SXW6.size();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj == null ? true : obj instanceof GraphRequest) {
            return ceTXybVl((GraphRequest) obj);
        }
        return -1;
    }

    public /* bridge */ boolean ivfTYNl(GraphRequest graphRequest) {
        return super.contains(graphRequest);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj == null ? true : obj instanceof GraphRequest) {
            return d3penA((GraphRequest) obj);
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: mTWLV, reason: merged with bridge method [inline-methods] */
    public GraphRequest get(int i10) {
        return (GraphRequest) this.zYD7SXW6.get(i10);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: myMyVU, reason: merged with bridge method [inline-methods] */
    public final /* bridge */ GraphRequest remove(int i10) {
        return ydGaB1bU(i10);
    }

    public final String nyeBEo() {
        return this.gmzPK;
    }

    public final LksRT6 q1ORKN() {
        return yxejkub();
    }

    public final List qLLw0g() {
        return GraphRequest.uYRSwDm.zPJpxWz(this);
    }

    public final String sMxPLer() {
        return this.fdmP9GD;
    }

    public /* bridge */ boolean sgXstV(GraphRequest graphRequest) {
        return super.remove(graphRequest);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return fk0tr();
    }

    public final List wtGiK9b() {
        return this.zYD7SXW6;
    }

    public GraphRequest ydGaB1bU(int i10) {
        return (GraphRequest) this.zYD7SXW6.remove(i10);
    }

    public final LksRT6 yxejkub() {
        return GraphRequest.uYRSwDm.uTIfLNK0(this);
    }

    public final void zDWsfFRp(MY3jR callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.xINpNt2d.contains(callback)) {
            return;
        }
        this.xINpNt2d.add(callback);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        if (obj == null ? true : obj instanceof GraphRequest) {
            return sgXstV((GraphRequest) obj);
        }
        return false;
    }

    public RkdvoZ(GraphRequest... requests) {
        Intrinsics.checkNotNullParameter(requests, "requests");
        this.gmzPK = String.valueOf(Integer.valueOf(pz7TsV.incrementAndGet()));
        this.xINpNt2d = new ArrayList();
        this.zYD7SXW6 = new ArrayList(ArraysKt.asList(requests));
    }
}
