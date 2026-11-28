package Sa;

import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class MY3jR extends RuntimeException {
    private static final long serialVersionUID = 3026362227162912146L;
    private Throwable cause;
    private final List<Throwable> exceptions;
    private final String message;

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class AAnYcst {
        public abstract AAnYcst eszJ2B0a(Object obj);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends AAnYcst {
        public final PrintWriter eszJ2B0a;

        public LNd998w(PrintWriter printWriter) {
            this.eszJ2B0a = printWriter;
        }

        @Override // Sa.MY3jR.AAnYcst
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public LNd998w eszJ2B0a(Object obj) {
            this.eszJ2B0a.print(obj);
            return this;
        }
    }

    /* JADX INFO: renamed from: Sa.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0181MY3jR extends RuntimeException {
        private static final long serialVersionUID = 3875212506787802066L;

        public C0181MY3jR(String str) {
            super(str);
        }

        @Override // java.lang.Throwable
        public synchronized Throwable fillInStackTrace() {
            return this;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends AAnYcst {
        public final PrintStream eszJ2B0a;

        public RFQ3AA8(PrintStream printStream) {
            this.eszJ2B0a = printStream;
        }

        @Override // Sa.MY3jR.AAnYcst
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public RFQ3AA8 eszJ2B0a(Object obj) {
            this.eszJ2B0a.print(obj);
            return this;
        }
    }

    public MY3jR(Throwable... thArr) {
        this(thArr == null ? Collections.singletonList(new NullPointerException("exceptions was null")) : Arrays.asList(thArr));
    }

    private void appendStackTrace(AAnYcst aAnYcst, Throwable th2, String str) {
        aAnYcst.eszJ2B0a(str).eszJ2B0a(th2).eszJ2B0a('\n');
        for (StackTraceElement stackTraceElement : th2.getStackTrace()) {
            aAnYcst.eszJ2B0a("\t\tat ").eszJ2B0a(stackTraceElement).eszJ2B0a('\n');
        }
        if (th2.getCause() != null) {
            aAnYcst.eszJ2B0a("\tCaused by: ");
            appendStackTrace(aAnYcst, th2.getCause(), "");
        }
    }

    @Override // java.lang.Throwable
    public synchronized Throwable getCause() {
        int i10;
        try {
            if (this.cause == null) {
                String property = System.getProperty("line.separator");
                if (this.exceptions.size() > 1) {
                    IdentityHashMap identityHashMap = new IdentityHashMap();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("Multiple exceptions (");
                    sb2.append(this.exceptions.size());
                    sb2.append(")");
                    sb2.append(property);
                    for (Throwable cause : this.exceptions) {
                        int i11 = 0;
                        while (cause != null) {
                            for (int i12 = 0; i12 < i11; i12++) {
                                sb2.append("  ");
                            }
                            sb2.append("|-- ");
                            sb2.append(cause.getClass().getCanonicalName());
                            sb2.append(": ");
                            String message = cause.getMessage();
                            if (message == null || !message.contains(property)) {
                                sb2.append(message);
                                sb2.append(property);
                            } else {
                                sb2.append(property);
                                for (String str : message.split(property)) {
                                    for (int i13 = 0; i13 < i11 + 2; i13++) {
                                        sb2.append("  ");
                                    }
                                    sb2.append(str);
                                    sb2.append(property);
                                }
                            }
                            int i14 = 0;
                            while (true) {
                                i10 = i11 + 2;
                                if (i14 >= i10) {
                                    break;
                                }
                                sb2.append("  ");
                                i14++;
                            }
                            StackTraceElement[] stackTrace = cause.getStackTrace();
                            if (stackTrace.length > 0) {
                                sb2.append("at ");
                                sb2.append(stackTrace[0]);
                                sb2.append(property);
                            }
                            if (identityHashMap.containsKey(cause)) {
                                Throwable cause2 = cause.getCause();
                                if (cause2 == null) {
                                    break;
                                }
                                for (int i15 = 0; i15 < i10; i15++) {
                                    sb2.append("  ");
                                }
                                sb2.append("|-- ");
                                sb2.append("(cause not expanded again) ");
                                sb2.append(cause2.getClass().getCanonicalName());
                                sb2.append(": ");
                                sb2.append(cause2.getMessage());
                                sb2.append(property);
                                break;
                            }
                            identityHashMap.put(cause, Boolean.TRUE);
                            cause = cause.getCause();
                            i11++;
                        }
                    }
                    this.cause = new C0181MY3jR(sb2.toString().trim());
                } else {
                    this.cause = this.exceptions.get(0);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.cause;
    }

    public List<Throwable> getExceptions() {
        return this.exceptions;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.message;
    }

    @Override // java.lang.Throwable
    public void printStackTrace() {
        printStackTrace(System.err);
    }

    public int size() {
        return this.exceptions.size();
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        printStackTrace(new RFQ3AA8(printStream));
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        printStackTrace(new LNd998w(printWriter));
    }

    public MY3jR(Iterable<? extends Throwable> iterable) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (iterable != null) {
            for (Throwable th2 : iterable) {
                if (th2 instanceof MY3jR) {
                    linkedHashSet.addAll(((MY3jR) th2).getExceptions());
                } else if (th2 != null) {
                    linkedHashSet.add(th2);
                } else {
                    linkedHashSet.add(new NullPointerException("Throwable was null!"));
                }
            }
        } else {
            linkedHashSet.add(new NullPointerException("errors was null"));
        }
        if (!linkedHashSet.isEmpty()) {
            List<Throwable> listUnmodifiableList = Collections.unmodifiableList(new ArrayList(linkedHashSet));
            this.exceptions = listUnmodifiableList;
            this.message = listUnmodifiableList.size() + " exceptions occurred. ";
            return;
        }
        throw new IllegalArgumentException("errors is empty");
    }

    private void printStackTrace(AAnYcst aAnYcst) {
        aAnYcst.eszJ2B0a(this).eszJ2B0a("\n");
        for (StackTraceElement stackTraceElement : getStackTrace()) {
            aAnYcst.eszJ2B0a("\tat ").eszJ2B0a(stackTraceElement).eszJ2B0a("\n");
        }
        int i10 = 1;
        for (Throwable th2 : this.exceptions) {
            aAnYcst.eszJ2B0a("  ComposedException ").eszJ2B0a(Integer.valueOf(i10)).eszJ2B0a(" :\n");
            appendStackTrace(aAnYcst, th2, "\t");
            i10++;
        }
        aAnYcst.eszJ2B0a("\n");
    }
}
