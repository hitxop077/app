package p119dr;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.JarURLConnection;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p090cr.FsJiNjAN;
import p090cr.JQAVH;
import p090cr.Kuh1mAB7;
import p090cr.Lx1jI;
import p090cr.UjGBKKw;
import p090cr.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class Bv3FS extends p090cr.Bv3FS {
    public final p090cr.Bv3FS fdmP9GD;
    public final Lazy vskcqLTQ;
    public final ClassLoader xINpNt2d;
    public static final MY3jR pz7TsV = new MY3jR(null);
    public static final UjGBKKw dNE3s = UjGBKKw.MY3jR.ivfTYNl(UjGBKKw.vo5p9AUA, "/", false, 1, null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final UjGBKKw aXYSYCVY() {
            return Bv3FS.dNE3s;
        }

        public final boolean eLbhX59K(UjGBKKw ujGBKKw) {
            return !StringsKt.endsWith(ujGBKKw.zPJpxWz(), ".class", true);
        }

        public final UjGBKKw zDWsfFRp(UjGBKKw ujGBKKw, UjGBKKw base) {
            Intrinsics.checkNotNullParameter(ujGBKKw, "<this>");
            Intrinsics.checkNotNullParameter(base, "base");
            return aXYSYCVY().yxejkub(StringsKt.replace$default(StringsKt.removePrefix(ujGBKKw.toString(), (CharSequence) base.toString()), '\\', '/', false, 4, (Object) null));
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ Bv3FS(ClassLoader classLoader, boolean z10, p090cr.Bv3FS bv3FS, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(classLoader, z10, (i10 & 4) != 0 ? p090cr.Bv3FS.vo5p9AUA : bv3FS);
    }

    private final UjGBKKw jdF33N(UjGBKKw ujGBKKw) {
        return dNE3s.uYRSwDm(ujGBKKw, true);
    }

    public static final boolean rrOpSI(SFMiYa entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        return pz7TsV.eLbhX59K(entry.aXYSYCVY());
    }

    public static final List z3luKc(Bv3FS bv3FS) {
        return bv3FS.egsKh(bv3FS.xINpNt2d);
    }

    public final List egsKh(ClassLoader classLoader) throws IOException {
        Enumeration<URL> resources = classLoader.getResources("");
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        ArrayList<URL> list = Collections.list(resources);
        Intrinsics.checkNotNullExpressionValue(list, "list(...)");
        ArrayList arrayList = new ArrayList();
        for (URL url : list) {
            Intrinsics.checkNotNull(url);
            Pair pairF4bPf = f4bPf(url);
            if (pairF4bPf != null) {
                arrayList.add(pairF4bPf);
            }
        }
        Enumeration<URL> resources2 = classLoader.getResources("META-INF/MANIFEST.MF");
        Intrinsics.checkNotNullExpressionValue(resources2, "getResources(...)");
        ArrayList<URL> list2 = Collections.list(resources2);
        Intrinsics.checkNotNullExpressionValue(list2, "list(...)");
        ArrayList arrayList2 = new ArrayList();
        for (URL url2 : list2) {
            Intrinsics.checkNotNull(url2);
            Pair pairFIz14cTt = fIz14cTt(url2);
            if (pairFIz14cTt != null) {
                arrayList2.add(pairFIz14cTt);
            }
        }
        return CollectionsKt.plus((Collection) arrayList, (Iterable) arrayList2);
    }

    public final Pair f4bPf(URL url) {
        if (Intrinsics.areEqual(url.getProtocol(), "file")) {
            return TuplesKt.to(this.fdmP9GD, UjGBKKw.MY3jR.zDWsfFRp(UjGBKKw.vo5p9AUA, new File(url.toURI()), false, 1, null));
        }
        return null;
    }

    public final Pair fIz14cTt(URL url) {
        int iLastIndexOf$default;
        String string = url.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (!StringsKt.startsWith$default(string, "jar:file:", false, 2, (Object) null) || (iLastIndexOf$default = StringsKt.lastIndexOf$default((CharSequence) string, "!", 0, false, 6, (Object) null)) == -1) {
            return null;
        }
        UjGBKKw.MY3jR mY3jR = UjGBKKw.vo5p9AUA;
        String strSubstring = string.substring(4, iLastIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return TuplesKt.to(O5Z56VT6.rjljd6i(UjGBKKw.MY3jR.zDWsfFRp(mY3jR, new File(URI.create(strSubstring)), false, 1, null), this.fdmP9GD, new Function1() { // from class: dr.Lx1jI
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(Bv3FS.rrOpSI((SFMiYa) obj));
            }
        }), dNE3s);
    }

    public final List gA0EO() {
        return (List) this.vskcqLTQ.getValue();
    }

    public final String gOqrBax(UjGBKKw ujGBKKw) {
        return jdF33N(ujGBKKw).uTIfLNK0(dNE3s).toString();
    }

    @Override // p090cr.Bv3FS
    public FsJiNjAN ivfTYNl(UjGBKKw file, boolean z10) throws IOException {
        Intrinsics.checkNotNullParameter(file, "file");
        throw new IOException(this + " is read-only");
    }

    @Override // p090cr.Bv3FS
    public JQAVH jAM6dcNA(UjGBKKw file) throws FileNotFoundException {
        Intrinsics.checkNotNullParameter(file, "file");
        if (!pz7TsV.eLbhX59K(file)) {
            throw new FileNotFoundException("file not found: " + file);
        }
        String strGOqrBax = gOqrBax(file);
        for (Pair pair : gA0EO()) {
            try {
                return ((p090cr.Bv3FS) pair.component1()).jAM6dcNA(((UjGBKKw) pair.component2()).yxejkub(strGOqrBax));
            } catch (FileNotFoundException unused) {
            }
        }
        throw new FileNotFoundException("file not found: " + file);
    }

    @Override // p090cr.Bv3FS
    public Kuh1mAB7 n84TFkA9(UjGBKKw file) throws IOException {
        Intrinsics.checkNotNullParameter(file, "file");
        if (!pz7TsV.eLbhX59K(file)) {
            throw new FileNotFoundException("file not found: " + file);
        }
        UjGBKKw ujGBKKw = dNE3s;
        URL resource = this.xINpNt2d.getResource(UjGBKKw.rJCQt16(ujGBKKw, file, false, 2, null).uTIfLNK0(ujGBKKw).toString());
        if (resource == null) {
            throw new FileNotFoundException("file not found: " + file);
        }
        URLConnection uRLConnectionOpenConnection = resource.openConnection();
        if (uRLConnectionOpenConnection instanceof JarURLConnection) {
            ((JarURLConnection) uRLConnectionOpenConnection).setUseCaches(false);
        }
        InputStream inputStream = uRLConnectionOpenConnection.getInputStream();
        Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
        return ZKBAd.zPJpxWz(inputStream);
    }

    @Override // p090cr.Bv3FS
    public void osx7Pl0E(UjGBKKw source, UjGBKKw target) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(target, "target");
        throw new IOException(this + " is read-only");
    }

    @Override // p090cr.Bv3FS
    public FsJiNjAN oyaOvpOs(UjGBKKw file, boolean z10) throws IOException {
        Intrinsics.checkNotNullParameter(file, "file");
        throw new IOException(this + " is read-only");
    }

    @Override // p090cr.Bv3FS
    public void q1ORKN(UjGBKKw path, boolean z10) throws IOException {
        Intrinsics.checkNotNullParameter(path, "path");
        throw new IOException(this + " is read-only");
    }

    @Override // p090cr.Bv3FS
    public Lx1jI rJCQt16(UjGBKKw path) {
        Intrinsics.checkNotNullParameter(path, "path");
        if (!pz7TsV.eLbhX59K(path)) {
            return null;
        }
        String strGOqrBax = gOqrBax(path);
        for (Pair pair : gA0EO()) {
            Lx1jI lx1jIRJCQt16 = ((p090cr.Bv3FS) pair.component1()).rJCQt16(((UjGBKKw) pair.component2()).yxejkub(strGOqrBax));
            if (lx1jIRJCQt16 != null) {
                return lx1jIRJCQt16;
            }
        }
        return null;
    }

    @Override // p090cr.Bv3FS
    public void rjljd6i(UjGBKKw dir, boolean z10) throws IOException {
        Intrinsics.checkNotNullParameter(dir, "dir");
        throw new IOException(this + " is read-only");
    }

    @Override // p090cr.Bv3FS
    public List uYRSwDm(UjGBKKw dir) throws FileNotFoundException {
        Intrinsics.checkNotNullParameter(dir, "dir");
        String strGOqrBax = gOqrBax(dir);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        boolean z10 = false;
        for (Pair pair : gA0EO()) {
            p090cr.Bv3FS bv3FS = (p090cr.Bv3FS) pair.component1();
            UjGBKKw ujGBKKw = (UjGBKKw) pair.component2();
            try {
                List listUYRSwDm = bv3FS.uYRSwDm(ujGBKKw.yxejkub(strGOqrBax));
                ArrayList arrayList = new ArrayList();
                for (Object obj : listUYRSwDm) {
                    if (pz7TsV.eLbhX59K((UjGBKKw) obj)) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(pz7TsV.zDWsfFRp((UjGBKKw) it2.next(), ujGBKKw));
                }
                CollectionsKt.addAll(linkedHashSet, arrayList2);
                z10 = true;
            } catch (IOException unused) {
            }
        }
        if (z10) {
            return CollectionsKt.toList(linkedHashSet);
        }
        throw new FileNotFoundException("file not found: " + dir);
    }

    public Bv3FS(ClassLoader classLoader, boolean z10, p090cr.Bv3FS systemFileSystem) {
        Intrinsics.checkNotNullParameter(classLoader, "classLoader");
        Intrinsics.checkNotNullParameter(systemFileSystem, "systemFileSystem");
        this.xINpNt2d = classLoader;
        this.fdmP9GD = systemFileSystem;
        this.vskcqLTQ = LazyKt.lazy(new Function0() { // from class: dr.JQAVH
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Bv3FS.z3luKc(this.njNibPNp);
            }
        });
        if (z10) {
            gA0EO().size();
        }
    }
}
