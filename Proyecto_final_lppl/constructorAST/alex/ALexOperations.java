package alex;

import constructorast.ClaseLexica;

public class ALexOperations {
  private AnalizadorLexicoTiny alex;
  public ALexOperations(AnalizadorLexicoTiny alex) {
   this.alex = alex;   
  }
  
  
  public UnidadLexica unidadId() {
     return new UnidadLexica(alex.fila(),alex.columna(),ClaseLexica.IDEN, alex.lexema()); 
  } 
  public UnidadLexica unidadIf() {
     return new UnidadLexica(alex.fila(),alex.columna(),ClaseLexica.IF); 
  } 
  public UnidadLexica unidadElse() {
     return new UnidadLexica(alex.fila(),alex.columna(),ClaseLexica.ELSE); 
  }
  public UnidadLexica unidadEnt() {
     return new UnidadLexica(alex.fila(),alex.columna(),ClaseLexica.ENT,alex.lexema()); 
  } 
  public UnidadLexica unidadTipoEnt() {
     return new UnidadLexica(alex.fila(),alex.columna(),ClaseLexica.TIPO_ENT); 
  }
  public UnidadLexica unidadTipoBool() {
     return new UnidadLexica(alex.fila(),alex.columna(),ClaseLexica.TIPO_BOOL); 
  }
  public UnidadLexica unidadTrue() {
     return new UnidadLexica(alex.fila(),alex.columna(),ClaseLexica.TRUE); 
  }
  public UnidadLexica unidadPorfavor() {
     return new UnidadLexica(alex.fila(),alex.columna(),ClaseLexica.PORFAVOR); 
  }
  public UnidadLexica unidadFalse() {
     return new UnidadLexica(alex.fila(),alex.columna(),ClaseLexica.FALSE); 
  }
  public UnidadLexica unidadSuma() {
     return new UnidadLexica(alex.fila(),alex.columna(),ClaseLexica.MAS); 
  } 
  public UnidadLexica unidadResta() {
     return new UnidadLexica(alex.fila(),alex.columna(),ClaseLexica.MENOS); 
  }
  public UnidadLexica unidadPAp() {
     return new UnidadLexica(alex.fila(),alex.columna(),ClaseLexica.PAP); 
  } 
  public UnidadLexica unidadPCierre() {
     return new UnidadLexica(alex.fila(),alex.columna(),ClaseLexica.PCIERRE); 
  }
  public UnidadLexica unidadCAp() {
     return new UnidadLexica(alex.fila(),alex.columna(),ClaseLexica.CAP); 
  } 
  public UnidadLexica unidadCCierre() {
     return new UnidadLexica(alex.fila(),alex.columna(),ClaseLexica.CCIERRE); 
  }  
  public UnidadLexica unidadIgual() {
     return new UnidadLexica(alex.fila(),alex.columna(),ClaseLexica.IGUAL); 
  } 
  public UnidadLexica unidadIgualIgual() {
     return new UnidadLexica(alex.fila(),alex.columna(),ClaseLexica.IGUALIGUAL); 
  }
  public UnidadLexica unidadMayor() {
     return new UnidadLexica(alex.fila(),alex.columna(),ClaseLexica.MAYOR); 
  }
  public UnidadLexica unidadPuntoComa() {
     return new UnidadLexica(alex.fila(),alex.columna(),ClaseLexica.PUNTOCOMA); 
  } 
  public UnidadLexica unidadEof() {
     return new UnidadLexica(alex.fila(),alex.columna(),ClaseLexica.EOF); 
  }

   public UnidadLexica unidadMultiplicacion() {
     return new UnidadLexica(alex.fila(),alex.columna(),ClaseLexica.MULTIPLICACION); 
  }

  public void error() {
    System.err.println("***"+alex.fila()+", "+alex.columna()+" Caracter inesperado: "+alex.lexema());
  }

  public UnidadLexica unidadMenor() {
    return new UnidadLexica(alex.fila(), alex.columna(), ClaseLexica.MENOR);
}

public UnidadLexica unidadMenorIgual() {
    return new UnidadLexica(alex.fila(), alex.columna(), ClaseLexica.MENORIGUAL);
}

public UnidadLexica unidadMayorIgual() {
    return new UnidadLexica(alex.fila(), alex.columna(), ClaseLexica.MAYORIGUAL);
}

public UnidadLexica unidadDistinto() {
    return new UnidadLexica(alex.fila(), alex.columna(), ClaseLexica.DISTINTO);
}

public UnidadLexica unidadAnd() {
    return new UnidadLexica(alex.fila(), alex.columna(), ClaseLexica.AND);
}

public UnidadLexica unidadOr() {
    return new UnidadLexica(alex.fila(), alex.columna(), ClaseLexica.OR);
}

public UnidadLexica unidadNot() {
    return new UnidadLexica(alex.fila(), alex.columna(), ClaseLexica.NOT);
}

public UnidadLexica unidadReal() {
    return new UnidadLexica(alex.fila(), alex.columna(), ClaseLexica.REAL, alex.lexema());
}

public UnidadLexica unidadWhile() {
    return new UnidadLexica(alex.fila(), alex.columna(), ClaseLexica.WHILE);
}
public UnidadLexica unidadWhif() {
    return new UnidadLexica(alex.fila(), alex.columna(), ClaseLexica.WHIF);
}

public UnidadLexica unidadFor() {
    return new UnidadLexica(alex.fila(), alex.columna(), ClaseLexica.FOR);
}
}
