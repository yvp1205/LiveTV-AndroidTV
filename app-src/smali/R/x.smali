.class public final synthetic LR/x;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic j:LR/y;

.field public final synthetic k:Ljava/lang/Object;

.field public final synthetic l:J


# direct methods
.method public synthetic constructor <init>(LR/y;Ljava/lang/Object;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR/x;->j:LR/y;

    iput-object p2, p0, LR/x;->k:Ljava/lang/Object;

    iput-wide p3, p0, LR/x;->l:J

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    .line 1
    iget-object v0, p0, LR/x;->j:LR/y;

    .line 2
    .line 3
    iget-object v0, v0, LR/y;->b:Lv/A;

    .line 4
    .line 5
    sget v1, Lr/w;->a:I

    .line 6
    .line 7
    iget-object v0, v0, Lv/A;->a:Lv/D;

    .line 8
    .line 9
    iget-object v1, v0, Lv/D;->r:Lw/c;

    .line 10
    .line 11
    invoke-virtual {v1}, Lw/c;->I()Lw/a;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    new-instance v3, LE/w;

    .line 16
    .line 17
    iget-object v4, p0, LR/x;->k:Ljava/lang/Object;

    .line 18
    .line 19
    iget-wide v5, p0, LR/x;->l:J

    .line 20
    .line 21
    invoke-direct {v3, v2, v4, v5, v6}, LE/w;-><init>(Lw/a;Ljava/lang/Object;J)V

    .line 22
    .line 23
    .line 24
    const/16 v5, 0x1a

    .line 25
    .line 26
    invoke-virtual {v1, v2, v5, v3}, Lw/c;->J(Lw/a;ILr/g;)V

    .line 27
    .line 28
    .line 29
    iget-object v1, v0, Lv/D;->M:Ljava/lang/Object;

    .line 30
    .line 31
    if-ne v1, v4, :cond_0

    .line 32
    .line 33
    iget-object v0, v0, Lv/D;->l:Lr/j;

    .line 34
    .line 35
    new-instance v1, Lv/t;

    .line 36
    .line 37
    const/4 v2, 0x2

    .line 38
    invoke-direct {v1, v2}, Lv/t;-><init>(I)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0, v5, v1}, Lr/j;->e(ILr/g;)V

    .line 42
    .line 43
    .line 44
    :cond_0
    return-void
.end method
