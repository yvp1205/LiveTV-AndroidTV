.class public interface abstract LM/o;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final c:LB/k;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LB/k;

    .line 2
    .line 3
    const/16 v1, 0xb

    .line 4
    .line 5
    invoke-direct {v0, v1}, LB/k;-><init>(I)V

    .line 6
    .line 7
    .line 8
    sput-object v0, LM/o;->c:LB/k;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public abstract b()J
.end method

.method public abstract next()Z
.end method

.method public abstract u()J
.end method
