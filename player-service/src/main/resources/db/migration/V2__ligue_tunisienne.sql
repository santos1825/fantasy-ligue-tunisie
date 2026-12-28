-- Personnalisation : ligue tunisienne (joueurs fictifs)
update club set name='Étoile du Sahel' where id=1;
update club set name='Espérance de Tunis' where id=2;
update club set name='Club Africain' where id=3;
update club set name='CS Sfaxien' where id=4;
update player set name='Aymen Trabelsi' where id=1;
update player set name='Youssef Gharbi' where id=2;
update player set name='Seif Mejri' where id=3;
update player set name='Wassim Jlassi' where id=4;
update player set name='Anis Chaabane' where id=5;
update player set name='Hamza Ayari' where id=6;
update player set name='Rami Bouzid' where id=7;
update player set name='Malek Sassi' where id=8;
insert into player(name,poste,price,club_id) values ('Nader Khelifi','GK',5.0,4),('Omar Dridi','DEF',5.0,3),('Skander Amri','FWD',9.0,2);
