.class public final LS0/H;
.super LS0/I;
.source "SourceFile"


# instance fields
.field public final transient l:I

.field public final transient m:I

.field public final synthetic n:LS0/I;


# direct methods
.method public constructor <init>(LS0/I;II)V
    .locals 0

    .line 1
    iput-object p1, p0, LS0/H;->n:LS0/I;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/util/AbstractCollection;-><init>()V

    .line 4
    .line 5
    .line 6
    iput p2, p0, LS0/H;->l:I

    .line 7
    .line 8
    iput p3, p0, LS0/H;->m:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final c()[Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LS0/H;->n:LS0/I;

    .line 2
    .line 3
    invoke-virtual {v0}, LS0/D;->c()[Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final d()I
    .locals 2

    .line 1
    iget-object v0, p0, LS0/H;->n:LS0/I;

    .line 2
    .line 3
    invoke-virtual {v0}, LS0/D;->e()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget v1, p0, LS0/H;->l:I

    .line 8
    .line 9
    add-int/2addr v0, v1

    .line 10
    iget v1, p0, LS0/H;->m:I

    .line 11
    .line 12
    add-int/2addr v0, v1

    .line 13
    return v0
.end method

.method public final e()I
    .locals 2

    .line 1
    iget-object v0, p0, LS0/H;->n:LS0/I;

    .line 2
    .line 3
    invoke-virtual {v0}, LS0/D;->e()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget v1, p0, LS0/H;->l:I

    .line 8
    .line 9
    add-int/2addr v0, v1

    .line 10
    return v0
.end method

.method public final f()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final get(I)Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, LS0/H;->m:I

    .line 2
    .line 3
    invoke-static {p1, v0}, La/a;->d(II)V

    .line 4
    .line 5
    .line 6
    iget v0, p0, LS0/H;->l:I

    .line 7
    .line 8
    add-int/2addr p1, v0

    .line 9
    iget-object v0, p0, LS0/H;->n:LS0/I;

    .line 10
    .line 11
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final iterator()Ljava/util/Iterator;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, LS0/I;->l(I)LS0/G;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    return-object v0
.end method

.method public final listIterator()Ljava/util/ListIterator;
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, v0}, LS0/I;->l(I)LS0/G;

    move-result-object v0

    return-object v0
.end method

.method public final bridge synthetic listIterator(I)Ljava/util/ListIterator;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, LS0/I;->l(I)LS0/G;

    move-result-object p1

    return-object p1
.end method

.method public final q(II)LS0/I;
    .locals 1

    .line 1
    iget v0, p0, LS0/H;->m:I

    .line 2
    .line 3
    invoke-static {p1, p2, v0}, La/a;->h(III)V

    .line 4
    .line 5
    .line 6
    iget v0, p0, LS0/H;->l:I

    .line 7
    .line 8
    add-int/2addr p1, v0

    .line 9
    add-int/2addr p2, v0

    .line 10
    iget-object v0, p0, LS0/H;->n:LS0/I;

    .line 11
    .line 12
    invoke-virtual {v0, p1, p2}, LS0/I;->q(II)LS0/I;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public final size()I
    .locals 1

    .line 1
    iget v0, p0, LS0/H;->m:I

    .line 2
    .line 3
    return v0
.end method

.method public final bridge synthetic subList(II)Ljava/util/List;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LS0/H;->q(II)LS0/I;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method
