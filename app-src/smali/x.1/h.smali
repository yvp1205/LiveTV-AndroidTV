.class public final synthetic Lx/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic j:LR/y;

.field public final synthetic k:Z


# direct methods
.method public synthetic constructor <init>(LR/y;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lx/h;->j:LR/y;

    iput-boolean p2, p0, Lx/h;->k:Z

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lx/h;->j:LR/y;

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
    iget-boolean v1, v0, Lv/D;->U:Z

    .line 10
    .line 11
    iget-boolean v2, p0, Lx/h;->k:Z

    .line 12
    .line 13
    if-ne v1, v2, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    iput-boolean v2, v0, Lv/D;->U:Z

    .line 17
    .line 18
    iget-object v0, v0, Lv/D;->l:Lr/j;

    .line 19
    .line 20
    new-instance v1, Lv/z;

    .line 21
    .line 22
    invoke-direct {v1, v2}, Lv/z;-><init>(Z)V

    .line 23
    .line 24
    .line 25
    const/16 v2, 0x17

    .line 26
    .line 27
    invoke-virtual {v0, v2, v1}, Lr/j;->e(ILr/g;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method
