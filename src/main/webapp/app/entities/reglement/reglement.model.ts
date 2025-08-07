import dayjs from 'dayjs/esm';
import { ILocataire } from 'app/entities/locataire/locataire.model';
import { IMoi } from 'app/entities/moi/moi.model';
import { IUtilidateur } from 'app/entities/utilidateur/utilidateur.model';

export interface IReglement {
  id: number;
  idreg?: number | null;
  annee?: number | null;
  date?: dayjs.Dayjs | null;
  montant?: number | null;
  montantlettres?: string | null;
  motif?: string | null;
  observ1?: string | null;
  observ2?: string | null;
  observ3?: string | null;
  reste?: number | null;
  locataire?: ILocataire | null;
  moi?: IMoi | null;
  utilidateur?: IUtilidateur | null;
  locataireRef?: ILocataire | null;
  moiRef?: IMoi | null;
  utilidateurRef?: IUtilidateur | null;
}

export type NewReglement = Omit<IReglement, 'id'> & { id: null };
