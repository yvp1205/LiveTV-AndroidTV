.class public final LR/j;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Landroid/content/Context;

.field public b:Z

.field public final c:Ljava/lang/Object;

.field public d:Ljava/lang/Object;

.field public e:Ljava/lang/Object;

.field public final f:Ljava/lang/Object;

.field public g:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    iput-object p1, p0, LR/j;->a:Landroid/content/Context;

    .line 10
    sget-object p1, Lx/b;->c:Lx/b;

    iput-object p1, p0, LR/j;->c:Ljava/lang/Object;

    .line 11
    sget-object p1, Lx/w;->a:Lx/w;

    iput-object p1, p0, LR/j;->e:Ljava/lang/Object;

    .line 12
    sget-object p1, Lx/w;->b:Lx/w;

    iput-object p1, p0, LR/j;->f:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;LR/r;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    iput-object p1, p0, LR/j;->a:Landroid/content/Context;

    .line 3
    iput-object p2, p0, LR/j;->c:Ljava/lang/Object;

    .line 4
    sget-object p1, LS0/I;->k:LS0/G;

    .line 5
    sget-object p1, LS0/Z;->n:LS0/Z;

    .line 6
    iput-object p1, p0, LR/j;->f:Ljava/lang/Object;

    .line 7
    sget-object p1, Lr/q;->a:Lr/q;

    iput-object p1, p0, LR/j;->g:Ljava/lang/Object;

    return-void
.end method
