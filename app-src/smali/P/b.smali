.class public final synthetic LP/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic j:LP/c;

.field public final synthetic k:I

.field public final synthetic l:J

.field public final synthetic m:J


# direct methods
.method public synthetic constructor <init>(LP/c;IJJ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LP/b;->j:LP/c;

    iput p2, p0, LP/b;->k:I

    iput-wide p3, p0, LP/b;->l:J

    iput-wide p5, p0, LP/b;->m:J

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 9

    .line 1
    iget-object v0, p0, LP/b;->j:LP/c;

    .line 2
    .line 3
    iget-object v0, v0, LP/c;->b:Lw/c;

    .line 4
    .line 5
    iget-object v1, v0, Lw/c;->d:LE/l;

    .line 6
    .line 7
    iget-object v2, v1, LE/l;->b:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v2, LS0/I;

    .line 10
    .line 11
    invoke-virtual {v2}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-eqz v2, :cond_0

    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    iget-object v1, v1, LE/l;->b:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v1, LS0/I;

    .line 22
    .line 23
    invoke-static {v1}, LS0/r;->j(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    check-cast v1, LL/C;

    .line 28
    .line 29
    :goto_0
    invoke-virtual {v0, v1}, Lw/c;->F(LL/C;)Lw/a;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    new-instance v2, Lq0/m;

    .line 34
    .line 35
    iget v4, p0, LP/b;->k:I

    .line 36
    .line 37
    iget-wide v5, p0, LP/b;->l:J

    .line 38
    .line 39
    iget-wide v7, p0, LP/b;->m:J

    .line 40
    .line 41
    invoke-direct/range {v2 .. v8}, Lq0/m;-><init>(Lw/a;IJJ)V

    .line 42
    .line 43
    .line 44
    const/16 v1, 0x3ee

    .line 45
    .line 46
    invoke-virtual {v0, v3, v1, v2}, Lw/c;->J(Lw/a;ILr/g;)V

    .line 47
    .line 48
    .line 49
    return-void
.end method
