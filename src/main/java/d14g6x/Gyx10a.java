package d14g6x;

import java.io.IOException;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Gyx10a extends Exception {
    private static final StackTraceElement[] EMPTY_ELEMENTS = new StackTraceElement[0];
    private static final long serialVersionUID = 1;
    private final List<Throwable> causes;
    private Class<?> dataClass;
    private wtq3v5k.MY3jR dataSource;
    private String detailMessage;
    private Exception exception;
    private wtq3v5k.XbU7b key;

    public Gyx10a(String str) {
        this(str, (List<Throwable>) Collections.EMPTY_LIST);
    }

    private void addRootCauses(Throwable th2, List<Throwable> list) {
        if (!(th2 instanceof Gyx10a)) {
            list.add(th2);
            return;
        }
        Iterator<Throwable> it2 = ((Gyx10a) th2).getCauses().iterator();
        while (it2.hasNext()) {
            addRootCauses(it2.next(), list);
        }
    }

    private static void appendCauses(List<Throwable> list, Appendable appendable) {
        try {
            appendCausesWrapped(list, appendable);
        } catch (IOException e10) {
            throw new RuntimeException(e10);
        }
    }

    private static void appendCausesWrapped(List<Throwable> list, Appendable appendable) throws IOException {
        int size = list.size();
        int i10 = 0;
        while (i10 < size) {
            int i11 = i10 + 1;
            appendable.append("Cause (").append(String.valueOf(i11)).append(" of ").append(String.valueOf(size)).append("): ");
            Throwable th2 = list.get(i10);
            if (th2 instanceof Gyx10a) {
                ((Gyx10a) th2).printStackTrace(appendable);
            } else {
                appendExceptionMessage(th2, appendable);
            }
            i10 = i11;
        }
    }

    private static void appendExceptionMessage(Throwable th2, Appendable appendable) {
        try {
            appendable.append(th2.getClass().toString()).append(": ").append(th2.getMessage()).append('\n');
        } catch (IOException unused) {
            throw new RuntimeException(th2);
        }
    }

    public List<Throwable> getCauses() {
        return this.causes;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        StringBuilder sb2 = new StringBuilder(71);
        sb2.append(this.detailMessage);
        sb2.append(this.dataClass != null ? ", " + this.dataClass : "");
        sb2.append(this.dataSource != null ? ", " + this.dataSource : "");
        sb2.append(this.key != null ? ", " + this.key : "");
        List<Throwable> rootCauses = getRootCauses();
        if (rootCauses.isEmpty()) {
            return sb2.toString();
        }
        if (rootCauses.size() == 1) {
            sb2.append("\nThere was 1 root cause:");
        } else {
            sb2.append("\nThere were ");
            sb2.append(rootCauses.size());
            sb2.append(" root causes:");
        }
        for (Throwable th2 : rootCauses) {
            sb2.append('\n');
            sb2.append(th2.getClass().getName());
            sb2.append('(');
            sb2.append(th2.getMessage());
            sb2.append(')');
        }
        sb2.append("\n call GlideException#logRootCauses(String) for more detail");
        return sb2.toString();
    }

    public Exception getOrigin() {
        return this.exception;
    }

    public List<Throwable> getRootCauses() {
        ArrayList arrayList = new ArrayList();
        addRootCauses(this, arrayList);
        return arrayList;
    }

    public void logRootCauses(String str) {
        List<Throwable> rootCauses = getRootCauses();
        int size = rootCauses.size();
        int i10 = 0;
        while (i10 < size) {
            int i11 = i10 + 1;
            rootCauses.get(i10);
            i10 = i11;
        }
    }

    @Override // java.lang.Throwable
    public void printStackTrace() {
        printStackTrace(System.err);
    }

    public void setLoggingDetails(wtq3v5k.XbU7b xbU7b, wtq3v5k.MY3jR mY3jR) {
        setLoggingDetails(xbU7b, mY3jR, null);
    }

    public void setOrigin(Exception exc) {
        this.exception = exc;
    }

    public Gyx10a(String str, Throwable th2) {
        this(str, (List<Throwable>) Collections.singletonList(th2));
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        printStackTrace((Appendable) printStream);
    }

    public void setLoggingDetails(wtq3v5k.XbU7b xbU7b, wtq3v5k.MY3jR mY3jR, Class<?> cls) {
        this.key = xbU7b;
        this.dataSource = mY3jR;
        this.dataClass = cls;
    }

    public Gyx10a(String str, List<Throwable> list) {
        this.detailMessage = str;
        setStackTrace(EMPTY_ELEMENTS);
        this.causes = list;
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        printStackTrace((Appendable) printWriter);
    }

    private void printStackTrace(Appendable appendable) {
        appendExceptionMessage(this, appendable);
        appendCauses(getCauses(), new MY3jR(appendable));
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class MY3jR implements Appendable {
        public final Appendable njNibPNp;
        public boolean vo5p9AUA = true;

        public MY3jR(Appendable appendable) {
            this.njNibPNp = appendable;
        }

        @Override // java.lang.Appendable
        public Appendable append(char c10) throws IOException {
            if (this.vo5p9AUA) {
                this.vo5p9AUA = false;
                this.njNibPNp.append("  ");
            }
            this.vo5p9AUA = c10 == '\n';
            this.njNibPNp.append(c10);
            return this;
        }

        public final CharSequence eszJ2B0a(CharSequence charSequence) {
            return charSequence == null ? "" : charSequence;
        }

        @Override // java.lang.Appendable
        public Appendable append(CharSequence charSequence) {
            CharSequence charSequenceEszJ2B0a = eszJ2B0a(charSequence);
            return append(charSequenceEszJ2B0a, 0, charSequenceEszJ2B0a.length());
        }

        @Override // java.lang.Appendable
        public Appendable append(CharSequence charSequence, int i10, int i11) throws IOException {
            CharSequence charSequenceEszJ2B0a = eszJ2B0a(charSequence);
            boolean z10 = false;
            if (this.vo5p9AUA) {
                this.vo5p9AUA = false;
                this.njNibPNp.append("  ");
            }
            if (charSequenceEszJ2B0a.length() > 0 && charSequenceEszJ2B0a.charAt(i11 - 1) == '\n') {
                z10 = true;
            }
            this.vo5p9AUA = z10;
            this.njNibPNp.append(charSequenceEszJ2B0a, i10, i11);
            return this;
        }
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        return this;
    }
}
