.class public final LL/l;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LL/e0;


# instance fields
.field public final j:LL/e0;

.field public final k:LS0/I;


# direct methods
.method public constructor <init>(LL/e0;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LL/l;->j:LL/e0;

    .line 5
    .line 6
    invoke-static {p2}, LS0/I;->j(Ljava/util/Collection;)LS0/I;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iput-object p1, p0, LL/l;->k:LS0/I;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final d()Z
    .locals 1

    .line 1
    iget-object v0, p0, LL/l;->j:LL/e0;

    .line 2
    .line 3
    invoke-interface {v0}, LL/e0;->d()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final g()J
    .locals 2

    .line 1
    iget-object v0, p0, LL/l;->j:LL/e0;

    .line 2
    .line 3
    invoke-interface {v0}, LL/e0;->g()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public final o(Lv/M;)Z
    .locals 1

    .line 1
    iget-object v0, p0, LL/l;->j:LL/e0;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LL/e0;->o(Lv/M;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final p()J
    .locals 2

    .line 1
    iget-object v0, p0, LL/l;->j:LL/e0;

    .line 2
    .line 3
    invoke-interface {v0}, LL/e0;->p()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public final v(J)V
    .locals 1

    .line 1
    iget-object v0, p0, LL/l;->j:LL/e0;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, LL/e0;->v(J)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
