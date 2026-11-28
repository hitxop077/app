package androidx.work.impl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class BgOcqi extends lf2n1xp.AAnYcst {
    public BgOcqi() {
        super(22, 23);
    }

    @Override // lf2n1xp.AAnYcst
    public void migrate(pg42gf77.RFQ3AA8 rfq3aa8) {
        rfq3aa8.qTUhfZ("ALTER TABLE `WorkSpec` ADD COLUMN `trace_tag` TEXT DEFAULT NULL");
    }
}
