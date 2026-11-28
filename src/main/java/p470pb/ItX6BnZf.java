package p470pb;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.internal.format.LNd998w;
import kotlinx.datetime.internal.format.U080F;
import kotlinx.datetime.internal.format.XbU7b;
import p440ob.PNhZ1c;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class ItX6BnZf extends p470pb.MY3jR {
    public static final AAnYcst aXYSYCVY = new AAnYcst(null);
    public final XbU7b eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ItX6BnZf eszJ2B0a(Function1 block) {
            Intrinsics.checkNotNullParameter(block, "block");
            MY3jR mY3jR = new MY3jR(new LNd998w());
            block.invoke(mY3jR);
            return new ItX6BnZf(mY3jR.eImdmIyv());
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements p470pb.AAnYcst, XbU7b {
        public final LNd998w eszJ2B0a;

        public MY3jR(LNd998w actualBuilder) {
            Intrinsics.checkNotNullParameter(actualBuilder, "actualBuilder");
            this.eszJ2B0a = actualBuilder;
        }

        @Override // pb.U080F.LNd998w
        public void aXYSYCVY(I1KGSb0S i1KGSb0S) {
            XbU7b.MY3jR.eLbhX59K(this, i1KGSb0S);
        }

        @Override // pb.U080F.LNd998w
        public void dUI84(int i10, int i11) {
            XbU7b.MY3jR.zDWsfFRp(this, i10, i11);
        }

        public XbU7b eImdmIyv() {
            return pb.AAnYcst.MY3jR.eLbhX59K(this);
        }

        @Override // p470pb.U080F
        public void ivfTYNl(String str) {
            pb.AAnYcst.MY3jR.zDWsfFRp(this, str);
        }

        @Override // p470pb.AAnYcst
        /* JADX INFO: renamed from: mK94T, reason: merged with bridge method [inline-methods] */
        public MY3jR yxejkub() {
            return new MY3jR(new LNd998w());
        }

        @Override // p470pb.AAnYcst
        public LNd998w oZ7qYn() {
            return this.eszJ2B0a;
        }

        @Override // p470pb.XbU7b
        public void osx7Pl0E(U080F structure) {
            Intrinsics.checkNotNullParameter(structure, "structure");
            oZ7qYn().eszJ2B0a(structure);
        }

        @Override // p470pb.AAnYcst
        public void qLLw0g(Function1[] function1Arr, Function1 function1) {
            pb.AAnYcst.MY3jR.eszJ2B0a(this, function1Arr, function1);
        }

        @Override // p470pb.AAnYcst
        public void rjljd6i(String str, Function1 function1) {
            pb.AAnYcst.MY3jR.aXYSYCVY(this, str, function1);
        }

        @Override // pb.U080F.LNd998w
        public void sMxPLer(I1KGSb0S i1KGSb0S) {
            XbU7b.MY3jR.aXYSYCVY(this, i1KGSb0S);
        }

        @Override // pb.U080F.LNd998w
        public void zPJpxWz(I1KGSb0S i1KGSb0S) {
            XbU7b.MY3jR.eszJ2B0a(this, i1KGSb0S);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ItX6BnZf(XbU7b actualFormat) {
        super(null);
        Intrinsics.checkNotNullParameter(actualFormat, "actualFormat");
        this.eszJ2B0a = actualFormat;
    }

    @Override // p470pb.MY3jR
    public XbU7b aXYSYCVY() {
        return this.eszJ2B0a;
    }

    @Override // p470pb.MY3jR
    /* JADX INFO: renamed from: ivfTYNl, reason: merged with bridge method [inline-methods] */
    public H8UuVVi eLbhX59K() {
        return GMtmhHQ.aXYSYCVY;
    }

    @Override // p470pb.MY3jR
    /* JADX INFO: renamed from: osx7Pl0E, reason: merged with bridge method [inline-methods] */
    public PNhZ1c zDWsfFRp(H8UuVVi intermediate) {
        Intrinsics.checkNotNullParameter(intermediate, "intermediate");
        return intermediate.zDWsfFRp();
    }
}
