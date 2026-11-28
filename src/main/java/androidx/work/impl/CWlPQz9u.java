package androidx.work.impl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class CWlPQz9u extends lf2n1xp.AAnYcst {
    public CWlPQz9u() {
        super(20, 21);
    }

    @Override // lf2n1xp.AAnYcst
    public void migrate(pg42gf77.RFQ3AA8 rfq3aa8) {
        rfq3aa8.qTUhfZ("ALTER TABLE `WorkSpec` ADD COLUMN `required_network_request` BLOB NOT NULL DEFAULT x''");
    }
}
