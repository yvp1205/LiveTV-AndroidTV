.class public interface abstract Lq0/l;
.super Ljava/lang/Object;
.source "SourceFile"


# virtual methods
.method public d([BII)Lq0/d;
    .locals 6

    .line 1
    invoke-static {}, LS0/I;->i()LS0/F;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    new-instance v5, LE/w;

    .line 6
    .line 7
    const/16 v0, 0x9

    .line 8
    .line 9
    invoke-direct {v5, p2, v0}, LE/w;-><init>(Ljava/lang/Object;I)V

    .line 10
    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    sget-object v4, Lq0/k;->c:Lq0/k;

    .line 14
    .line 15
    move-object v0, p0

    .line 16
    move-object v1, p1

    .line 17
    move v3, p3

    .line 18
    invoke-interface/range {v0 .. v5}, Lq0/l;->f([BIILq0/k;Lr/c;)V

    .line 19
    .line 20
    .line 21
    new-instance p1, Lq0/b;

    .line 22
    .line 23
    invoke-virtual {p2}, LS0/F;->f()LS0/Z;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    invoke-direct {p1, p2}, Lq0/b;-><init>(LS0/Z;)V

    .line 28
    .line 29
    .line 30
    return-object p1
.end method

.method public abstract f([BIILq0/k;Lr/c;)V
.end method

.method public abstract h()I
.end method

.method public reset()V
    .locals 0

    .line 1
    return-void
.end method
