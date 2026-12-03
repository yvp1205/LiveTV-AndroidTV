.class public final Ln0/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ln0/b;


# instance fields
.field public final a:I

.field public final b:I

.field public final c:Ljava/lang/Object;


# direct methods
.method public constructor <init>(IILandroid/util/SparseArray;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput p1, p0, Ln0/e;->a:I

    .line 3
    iput p2, p0, Ln0/e;->b:I

    .line 4
    iput-object p3, p0, Ln0/e;->c:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Ls/c;Lo/n;)V
    .locals 3

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    iget-object p1, p1, Ls/c;->l:Lr/o;

    iput-object p1, p0, Ln0/e;->c:Ljava/lang/Object;

    const/16 v0, 0xc

    .line 7
    invoke-virtual {p1, v0}, Lr/o;->G(I)V

    .line 8
    invoke-virtual {p1}, Lr/o;->y()I

    move-result v0

    .line 9
    const-string v1, "audio/raw"

    iget-object v2, p2, Lo/n;->n:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    .line 10
    iget v1, p2, Lo/n;->E:I

    iget p2, p2, Lo/n;->C:I

    invoke-static {v1, p2}, Lr/w;->z(II)I

    move-result p2

    if-eqz v0, :cond_0

    .line 11
    rem-int v1, v0, p2

    if-eqz v1, :cond_1

    .line 12
    :cond_0
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Audio sample size mismatch. stsd sample size: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, ", stsz sample size: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "BoxParsers"

    invoke-static {v1, v0}, Lr/k;->w(Ljava/lang/String;Ljava/lang/String;)V

    move v0, p2

    :cond_1
    if-nez v0, :cond_2

    const/4 v0, -0x1

    .line 13
    :cond_2
    iput v0, p0, Ln0/e;->a:I

    .line 14
    invoke-virtual {p1}, Lr/o;->y()I

    move-result p1

    iput p1, p0, Ln0/e;->b:I

    return-void
.end method


# virtual methods
.method public a()I
    .locals 1

    .line 1
    iget v0, p0, Ln0/e;->a:I

    .line 2
    .line 3
    return v0
.end method

.method public b()I
    .locals 1

    .line 1
    iget v0, p0, Ln0/e;->b:I

    .line 2
    .line 3
    return v0
.end method

.method public c()I
    .locals 2

    .line 1
    const/4 v0, -0x1

    .line 2
    iget v1, p0, Ln0/e;->a:I

    .line 3
    .line 4
    if-ne v1, v0, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Ln0/e;->c:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lr/o;

    .line 9
    .line 10
    invoke-virtual {v0}, Lr/o;->y()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    return v0

    .line 15
    :cond_0
    return v1
.end method
