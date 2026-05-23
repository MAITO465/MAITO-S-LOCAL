<?php
interface DataAccessObject {
    public function insert($entity);
    public function update($entity);
    public function delete($entity);
    public function findById($id);
    public function findAll();
}
?>
