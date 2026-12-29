// ORM class for table 'machine_events'
// WARNING: This class is AUTO-GENERATED. Modify at your own risk.
//
// Debug information:
// Generated date: Wed Dec 16 19:38:43 UTC 2026
// For connector: org.apache.sqoop.manager.MySQLManager
import org.apache.hadoop.io.BytesWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.io.Writable;
import org.apache.hadoop.mapred.lib.db.DBWritable;
import com.cloudera.sqoop.lib.JdbcWritableBridge;
import com.cloudera.sqoop.lib.DelimiterSet;
import com.cloudera.sqoop.lib.FieldFormatter;
import com.cloudera.sqoop.lib.RecordParser;
import com.cloudera.sqoop.lib.BooleanParser;
import com.cloudera.sqoop.lib.BlobRef;
import com.cloudera.sqoop.lib.ClobRef;
import com.cloudera.sqoop.lib.LargeObjectLoader;
import com.cloudera.sqoop.lib.SqoopRecord;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.sql.Date;
import java.sql.Time;
import java.sql.Timestamp;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class machine_events extends SqoopRecord  implements DBWritable, Writable {
  private final int PROTOCOL_VERSION = 3;
  public int getClassFormatVersion() { return PROTOCOL_VERSION; }
  protected ResultSet __cur_result_set;
  private Integer event_id;
  public Integer get_event_id() {
    return event_id;
  }
  public void set_event_id(Integer event_id) {
    this.event_id = event_id;
  }
  public machine_events with_event_id(Integer event_id) {
    this.event_id = event_id;
    return this;
  }
  private String event_type;
  public String get_event_type() {
    return event_type;
  }
  public void set_event_type(String event_type) {
    this.event_type = event_type;
  }
  public machine_events with_event_type(String event_type) {
    this.event_type = event_type;
    return this;
  }
  private Integer source_event_id;
  public Integer get_source_event_id() {
    return source_event_id;
  }
  public void set_source_event_id(Integer source_event_id) {
    this.source_event_id = source_event_id;
  }
  public machine_events with_source_event_id(Integer source_event_id) {
    this.source_event_id = source_event_id;
    return this;
  }
  private java.sql.Timestamp event_time;
  public java.sql.Timestamp get_event_time() {
    return event_time;
  }
  public void set_event_time(java.sql.Timestamp event_time) {
    this.event_time = event_time;
  }
  public machine_events with_event_time(java.sql.Timestamp event_time) {
    this.event_time = event_time;
    return this;
  }
  private Integer year;
  public Integer get_year() {
    return year;
  }
  public void set_year(Integer year) {
    this.year = year;
  }
  public machine_events with_year(Integer year) {
    this.year = year;
    return this;
  }
  private Integer month;
  public Integer get_month() {
    return month;
  }
  public void set_month(Integer month) {
    this.month = month;
  }
  public machine_events with_month(Integer month) {
    this.month = month;
    return this;
  }
  private Integer hour;
  public Integer get_hour() {
    return hour;
  }
  public void set_hour(Integer hour) {
    this.hour = hour;
  }
  public machine_events with_hour(Integer hour) {
    this.hour = hour;
    return this;
  }
  private Integer machine_id;
  public Integer get_machine_id() {
    return machine_id;
  }
  public void set_machine_id(Integer machine_id) {
    this.machine_id = machine_id;
  }
  public machine_events with_machine_id(Integer machine_id) {
    this.machine_id = machine_id;
    return this;
  }
  private String model;
  public String get_model() {
    return model;
  }
  public void set_model(String model) {
    this.model = model;
  }
  public machine_events with_model(String model) {
    this.model = model;
    return this;
  }
  private Integer age;
  public Integer get_age() {
    return age;
  }
  public void set_age(Integer age) {
    this.age = age;
  }
  public machine_events with_age(Integer age) {
    this.age = age;
    return this;
  }
  private String component;
  public String get_component() {
    return component;
  }
  public void set_component(String component) {
    this.component = component;
  }
  public machine_events with_component(String component) {
    this.component = component;
    return this;
  }
  private String component_description;
  public String get_component_description() {
    return component_description;
  }
  public void set_component_description(String component_description) {
    this.component_description = component_description;
  }
  public machine_events with_component_description(String component_description) {
    this.component_description = component_description;
    return this;
  }
  private String error_id;
  public String get_error_id() {
    return error_id;
  }
  public void set_error_id(String error_id) {
    this.error_id = error_id;
  }
  public machine_events with_error_id(String error_id) {
    this.error_id = error_id;
    return this;
  }
  private Integer errors_prior_24h;
  public Integer get_errors_prior_24h() {
    return errors_prior_24h;
  }
  public void set_errors_prior_24h(Integer errors_prior_24h) {
    this.errors_prior_24h = errors_prior_24h;
  }
  public machine_events with_errors_prior_24h(Integer errors_prior_24h) {
    this.errors_prior_24h = errors_prior_24h;
    return this;
  }
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (!(o instanceof machine_events)) {
      return false;
    }
    machine_events that = (machine_events) o;
    boolean equal = true;
    equal = equal && (this.event_id == null ? that.event_id == null : this.event_id.equals(that.event_id));
    equal = equal && (this.event_type == null ? that.event_type == null : this.event_type.equals(that.event_type));
    equal = equal && (this.source_event_id == null ? that.source_event_id == null : this.source_event_id.equals(that.source_event_id));
    equal = equal && (this.event_time == null ? that.event_time == null : this.event_time.equals(that.event_time));
    equal = equal && (this.year == null ? that.year == null : this.year.equals(that.year));
    equal = equal && (this.month == null ? that.month == null : this.month.equals(that.month));
    equal = equal && (this.hour == null ? that.hour == null : this.hour.equals(that.hour));
    equal = equal && (this.machine_id == null ? that.machine_id == null : this.machine_id.equals(that.machine_id));
    equal = equal && (this.model == null ? that.model == null : this.model.equals(that.model));
    equal = equal && (this.age == null ? that.age == null : this.age.equals(that.age));
    equal = equal && (this.component == null ? that.component == null : this.component.equals(that.component));
    equal = equal && (this.component_description == null ? that.component_description == null : this.component_description.equals(that.component_description));
    equal = equal && (this.error_id == null ? that.error_id == null : this.error_id.equals(that.error_id));
    equal = equal && (this.errors_prior_24h == null ? that.errors_prior_24h == null : this.errors_prior_24h.equals(that.errors_prior_24h));
    return equal;
  }
  public boolean equals0(Object o) {
    if (this == o) {
      return true;
    }
    if (!(o instanceof machine_events)) {
      return false;
    }
    machine_events that = (machine_events) o;
    boolean equal = true;
    equal = equal && (this.event_id == null ? that.event_id == null : this.event_id.equals(that.event_id));
    equal = equal && (this.event_type == null ? that.event_type == null : this.event_type.equals(that.event_type));
    equal = equal && (this.source_event_id == null ? that.source_event_id == null : this.source_event_id.equals(that.source_event_id));
    equal = equal && (this.event_time == null ? that.event_time == null : this.event_time.equals(that.event_time));
    equal = equal && (this.year == null ? that.year == null : this.year.equals(that.year));
    equal = equal && (this.month == null ? that.month == null : this.month.equals(that.month));
    equal = equal && (this.hour == null ? that.hour == null : this.hour.equals(that.hour));
    equal = equal && (this.machine_id == null ? that.machine_id == null : this.machine_id.equals(that.machine_id));
    equal = equal && (this.model == null ? that.model == null : this.model.equals(that.model));
    equal = equal && (this.age == null ? that.age == null : this.age.equals(that.age));
    equal = equal && (this.component == null ? that.component == null : this.component.equals(that.component));
    equal = equal && (this.component_description == null ? that.component_description == null : this.component_description.equals(that.component_description));
    equal = equal && (this.error_id == null ? that.error_id == null : this.error_id.equals(that.error_id));
    equal = equal && (this.errors_prior_24h == null ? that.errors_prior_24h == null : this.errors_prior_24h.equals(that.errors_prior_24h));
    return equal;
  }
  public void readFields(ResultSet __dbResults) throws SQLException {
    this.__cur_result_set = __dbResults;
    this.event_id = JdbcWritableBridge.readInteger(1, __dbResults);
    this.event_type = JdbcWritableBridge.readString(2, __dbResults);
    this.source_event_id = JdbcWritableBridge.readInteger(3, __dbResults);
    this.event_time = JdbcWritableBridge.readTimestamp(4, __dbResults);
    this.year = JdbcWritableBridge.readInteger(5, __dbResults);
    this.month = JdbcWritableBridge.readInteger(6, __dbResults);
    this.hour = JdbcWritableBridge.readInteger(7, __dbResults);
    this.machine_id = JdbcWritableBridge.readInteger(8, __dbResults);
    this.model = JdbcWritableBridge.readString(9, __dbResults);
    this.age = JdbcWritableBridge.readInteger(10, __dbResults);
    this.component = JdbcWritableBridge.readString(11, __dbResults);
    this.component_description = JdbcWritableBridge.readString(12, __dbResults);
    this.error_id = JdbcWritableBridge.readString(13, __dbResults);
    this.errors_prior_24h = JdbcWritableBridge.readInteger(14, __dbResults);
  }
  public void readFields0(ResultSet __dbResults) throws SQLException {
    this.event_id = JdbcWritableBridge.readInteger(1, __dbResults);
    this.event_type = JdbcWritableBridge.readString(2, __dbResults);
    this.source_event_id = JdbcWritableBridge.readInteger(3, __dbResults);
    this.event_time = JdbcWritableBridge.readTimestamp(4, __dbResults);
    this.year = JdbcWritableBridge.readInteger(5, __dbResults);
    this.month = JdbcWritableBridge.readInteger(6, __dbResults);
    this.hour = JdbcWritableBridge.readInteger(7, __dbResults);
    this.machine_id = JdbcWritableBridge.readInteger(8, __dbResults);
    this.model = JdbcWritableBridge.readString(9, __dbResults);
    this.age = JdbcWritableBridge.readInteger(10, __dbResults);
    this.component = JdbcWritableBridge.readString(11, __dbResults);
    this.component_description = JdbcWritableBridge.readString(12, __dbResults);
    this.error_id = JdbcWritableBridge.readString(13, __dbResults);
    this.errors_prior_24h = JdbcWritableBridge.readInteger(14, __dbResults);
  }
  public void loadLargeObjects(LargeObjectLoader __loader)
      throws SQLException, IOException, InterruptedException {
  }
  public void loadLargeObjects0(LargeObjectLoader __loader)
      throws SQLException, IOException, InterruptedException {
  }
  public void write(PreparedStatement __dbStmt) throws SQLException {
    write(__dbStmt, 0);
  }

  public int write(PreparedStatement __dbStmt, int __off) throws SQLException {
    JdbcWritableBridge.writeInteger(event_id, 1 + __off, 4, __dbStmt);
    JdbcWritableBridge.writeString(event_type, 2 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeInteger(source_event_id, 3 + __off, 4, __dbStmt);
    JdbcWritableBridge.writeTimestamp(event_time, 4 + __off, 93, __dbStmt);
    JdbcWritableBridge.writeInteger(year, 5 + __off, 4, __dbStmt);
    JdbcWritableBridge.writeInteger(month, 6 + __off, 4, __dbStmt);
    JdbcWritableBridge.writeInteger(hour, 7 + __off, 4, __dbStmt);
    JdbcWritableBridge.writeInteger(machine_id, 8 + __off, 4, __dbStmt);
    JdbcWritableBridge.writeString(model, 9 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeInteger(age, 10 + __off, 4, __dbStmt);
    JdbcWritableBridge.writeString(component, 11 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(component_description, 12 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(error_id, 13 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeInteger(errors_prior_24h, 14 + __off, 4, __dbStmt);
    return 14;
  }
  public void write0(PreparedStatement __dbStmt, int __off) throws SQLException {
    JdbcWritableBridge.writeInteger(event_id, 1 + __off, 4, __dbStmt);
    JdbcWritableBridge.writeString(event_type, 2 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeInteger(source_event_id, 3 + __off, 4, __dbStmt);
    JdbcWritableBridge.writeTimestamp(event_time, 4 + __off, 93, __dbStmt);
    JdbcWritableBridge.writeInteger(year, 5 + __off, 4, __dbStmt);
    JdbcWritableBridge.writeInteger(month, 6 + __off, 4, __dbStmt);
    JdbcWritableBridge.writeInteger(hour, 7 + __off, 4, __dbStmt);
    JdbcWritableBridge.writeInteger(machine_id, 8 + __off, 4, __dbStmt);
    JdbcWritableBridge.writeString(model, 9 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeInteger(age, 10 + __off, 4, __dbStmt);
    JdbcWritableBridge.writeString(component, 11 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(component_description, 12 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(error_id, 13 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeInteger(errors_prior_24h, 14 + __off, 4, __dbStmt);
  }
  public void readFields(DataInput __dataIn) throws IOException {
this.readFields0(__dataIn);  }
  public void readFields0(DataInput __dataIn) throws IOException {
    if (__dataIn.readBoolean()) { 
        this.event_id = null;
    } else {
    this.event_id = Integer.valueOf(__dataIn.readInt());
    }
    if (__dataIn.readBoolean()) { 
        this.event_type = null;
    } else {
    this.event_type = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.source_event_id = null;
    } else {
    this.source_event_id = Integer.valueOf(__dataIn.readInt());
    }
    if (__dataIn.readBoolean()) { 
        this.event_time = null;
    } else {
    this.event_time = new Timestamp(__dataIn.readLong());
    this.event_time.setNanos(__dataIn.readInt());
    }
    if (__dataIn.readBoolean()) { 
        this.year = null;
    } else {
    this.year = Integer.valueOf(__dataIn.readInt());
    }
    if (__dataIn.readBoolean()) { 
        this.month = null;
    } else {
    this.month = Integer.valueOf(__dataIn.readInt());
    }
    if (__dataIn.readBoolean()) { 
        this.hour = null;
    } else {
    this.hour = Integer.valueOf(__dataIn.readInt());
    }
    if (__dataIn.readBoolean()) { 
        this.machine_id = null;
    } else {
    this.machine_id = Integer.valueOf(__dataIn.readInt());
    }
    if (__dataIn.readBoolean()) { 
        this.model = null;
    } else {
    this.model = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.age = null;
    } else {
    this.age = Integer.valueOf(__dataIn.readInt());
    }
    if (__dataIn.readBoolean()) { 
        this.component = null;
    } else {
    this.component = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.component_description = null;
    } else {
    this.component_description = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.error_id = null;
    } else {
    this.error_id = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.errors_prior_24h = null;
    } else {
    this.errors_prior_24h = Integer.valueOf(__dataIn.readInt());
    }
  }
  public void write(DataOutput __dataOut) throws IOException {
    if (null == this.event_id) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.event_id);
    }
    if (null == this.event_type) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, event_type);
    }
    if (null == this.source_event_id) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.source_event_id);
    }
    if (null == this.event_time) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeLong(this.event_time.getTime());
    __dataOut.writeInt(this.event_time.getNanos());
    }
    if (null == this.year) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.year);
    }
    if (null == this.month) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.month);
    }
    if (null == this.hour) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.hour);
    }
    if (null == this.machine_id) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.machine_id);
    }
    if (null == this.model) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, model);
    }
    if (null == this.age) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.age);
    }
    if (null == this.component) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, component);
    }
    if (null == this.component_description) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, component_description);
    }
    if (null == this.error_id) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, error_id);
    }
    if (null == this.errors_prior_24h) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.errors_prior_24h);
    }
  }
  public void write0(DataOutput __dataOut) throws IOException {
    if (null == this.event_id) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.event_id);
    }
    if (null == this.event_type) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, event_type);
    }
    if (null == this.source_event_id) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.source_event_id);
    }
    if (null == this.event_time) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeLong(this.event_time.getTime());
    __dataOut.writeInt(this.event_time.getNanos());
    }
    if (null == this.year) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.year);
    }
    if (null == this.month) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.month);
    }
    if (null == this.hour) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.hour);
    }
    if (null == this.machine_id) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.machine_id);
    }
    if (null == this.model) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, model);
    }
    if (null == this.age) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.age);
    }
    if (null == this.component) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, component);
    }
    if (null == this.component_description) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, component_description);
    }
    if (null == this.error_id) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, error_id);
    }
    if (null == this.errors_prior_24h) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.errors_prior_24h);
    }
  }
  private static final DelimiterSet __outputDelimiters = new DelimiterSet((char) 44, (char) 10, (char) 0, (char) 0, false);
  public String toString() {
    return toString(__outputDelimiters, true);
  }
  public String toString(DelimiterSet delimiters) {
    return toString(delimiters, true);
  }
  public String toString(boolean useRecordDelim) {
    return toString(__outputDelimiters, useRecordDelim);
  }
  public String toString(DelimiterSet delimiters, boolean useRecordDelim) {
    StringBuilder __sb = new StringBuilder();
    char fieldDelim = delimiters.getFieldsTerminatedBy();
    __sb.append(FieldFormatter.escapeAndEnclose(event_id==null?"null":"" + event_id, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(event_type==null?"null":event_type, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(source_event_id==null?"null":"" + source_event_id, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(event_time==null?"null":"" + event_time, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(year==null?"null":"" + year, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(month==null?"null":"" + month, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(hour==null?"null":"" + hour, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(machine_id==null?"null":"" + machine_id, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(model==null?"null":model, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(age==null?"null":"" + age, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(component==null?"null":component, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(component_description==null?"null":component_description, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(error_id==null?"null":error_id, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(errors_prior_24h==null?"null":"" + errors_prior_24h, delimiters));
    if (useRecordDelim) {
      __sb.append(delimiters.getLinesTerminatedBy());
    }
    return __sb.toString();
  }
  public void toString0(DelimiterSet delimiters, StringBuilder __sb, char fieldDelim) {
    __sb.append(FieldFormatter.escapeAndEnclose(event_id==null?"null":"" + event_id, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(event_type==null?"null":event_type, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(source_event_id==null?"null":"" + source_event_id, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(event_time==null?"null":"" + event_time, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(year==null?"null":"" + year, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(month==null?"null":"" + month, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(hour==null?"null":"" + hour, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(machine_id==null?"null":"" + machine_id, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(model==null?"null":model, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(age==null?"null":"" + age, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(component==null?"null":component, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(component_description==null?"null":component_description, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(error_id==null?"null":error_id, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(errors_prior_24h==null?"null":"" + errors_prior_24h, delimiters));
  }
  private static final DelimiterSet __inputDelimiters = new DelimiterSet((char) 44, (char) 10, (char) 0, (char) 0, false);
  private RecordParser __parser;
  public void parse(Text __record) throws RecordParser.ParseError {
    if (null == this.__parser) {
      this.__parser = new RecordParser(__inputDelimiters);
    }
    List<String> __fields = this.__parser.parseRecord(__record);
    __loadFromFields(__fields);
  }

  public void parse(CharSequence __record) throws RecordParser.ParseError {
    if (null == this.__parser) {
      this.__parser = new RecordParser(__inputDelimiters);
    }
    List<String> __fields = this.__parser.parseRecord(__record);
    __loadFromFields(__fields);
  }

  public void parse(byte [] __record) throws RecordParser.ParseError {
    if (null == this.__parser) {
      this.__parser = new RecordParser(__inputDelimiters);
    }
    List<String> __fields = this.__parser.parseRecord(__record);
    __loadFromFields(__fields);
  }

  public void parse(char [] __record) throws RecordParser.ParseError {
    if (null == this.__parser) {
      this.__parser = new RecordParser(__inputDelimiters);
    }
    List<String> __fields = this.__parser.parseRecord(__record);
    __loadFromFields(__fields);
  }

  public void parse(ByteBuffer __record) throws RecordParser.ParseError {
    if (null == this.__parser) {
      this.__parser = new RecordParser(__inputDelimiters);
    }
    List<String> __fields = this.__parser.parseRecord(__record);
    __loadFromFields(__fields);
  }

  public void parse(CharBuffer __record) throws RecordParser.ParseError {
    if (null == this.__parser) {
      this.__parser = new RecordParser(__inputDelimiters);
    }
    List<String> __fields = this.__parser.parseRecord(__record);
    __loadFromFields(__fields);
  }

  private void __loadFromFields(List<String> fields) {
    Iterator<String> __it = fields.listIterator();
    String __cur_str = null;
    try {
    __cur_str = __it.next();
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.event_id = null; } else {
      this.event_id = Integer.valueOf(__cur_str);
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null")) { this.event_type = null; } else {
      this.event_type = __cur_str;
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.source_event_id = null; } else {
      this.source_event_id = Integer.valueOf(__cur_str);
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.event_time = null; } else {
      this.event_time = java.sql.Timestamp.valueOf(__cur_str);
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.year = null; } else {
      this.year = Integer.valueOf(__cur_str);
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.month = null; } else {
      this.month = Integer.valueOf(__cur_str);
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.hour = null; } else {
      this.hour = Integer.valueOf(__cur_str);
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.machine_id = null; } else {
      this.machine_id = Integer.valueOf(__cur_str);
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null")) { this.model = null; } else {
      this.model = __cur_str;
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.age = null; } else {
      this.age = Integer.valueOf(__cur_str);
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null")) { this.component = null; } else {
      this.component = __cur_str;
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null")) { this.component_description = null; } else {
      this.component_description = __cur_str;
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null")) { this.error_id = null; } else {
      this.error_id = __cur_str;
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.errors_prior_24h = null; } else {
      this.errors_prior_24h = Integer.valueOf(__cur_str);
    }

    } catch (RuntimeException e) {    throw new RuntimeException("Can't parse input data: '" + __cur_str + "'", e);    }  }

  private void __loadFromFields0(Iterator<String> __it) {
    String __cur_str = null;
    try {
    __cur_str = __it.next();
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.event_id = null; } else {
      this.event_id = Integer.valueOf(__cur_str);
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null")) { this.event_type = null; } else {
      this.event_type = __cur_str;
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.source_event_id = null; } else {
      this.source_event_id = Integer.valueOf(__cur_str);
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.event_time = null; } else {
      this.event_time = java.sql.Timestamp.valueOf(__cur_str);
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.year = null; } else {
      this.year = Integer.valueOf(__cur_str);
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.month = null; } else {
      this.month = Integer.valueOf(__cur_str);
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.hour = null; } else {
      this.hour = Integer.valueOf(__cur_str);
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.machine_id = null; } else {
      this.machine_id = Integer.valueOf(__cur_str);
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null")) { this.model = null; } else {
      this.model = __cur_str;
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.age = null; } else {
      this.age = Integer.valueOf(__cur_str);
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null")) { this.component = null; } else {
      this.component = __cur_str;
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null")) { this.component_description = null; } else {
      this.component_description = __cur_str;
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null")) { this.error_id = null; } else {
      this.error_id = __cur_str;
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.errors_prior_24h = null; } else {
      this.errors_prior_24h = Integer.valueOf(__cur_str);
    }

    } catch (RuntimeException e) {    throw new RuntimeException("Can't parse input data: '" + __cur_str + "'", e);    }  }

  public Object clone() throws CloneNotSupportedException {
    machine_events o = (machine_events) super.clone();
    o.event_time = (o.event_time != null) ? (java.sql.Timestamp) o.event_time.clone() : null;
    return o;
  }

  public void clone0(machine_events o) throws CloneNotSupportedException {
    o.event_time = (o.event_time != null) ? (java.sql.Timestamp) o.event_time.clone() : null;
  }

  public Map<String, Object> getFieldMap() {
    Map<String, Object> __sqoop$field_map = new TreeMap<String, Object>();
    __sqoop$field_map.put("event_id", this.event_id);
    __sqoop$field_map.put("event_type", this.event_type);
    __sqoop$field_map.put("source_event_id", this.source_event_id);
    __sqoop$field_map.put("event_time", this.event_time);
    __sqoop$field_map.put("year", this.year);
    __sqoop$field_map.put("month", this.month);
    __sqoop$field_map.put("hour", this.hour);
    __sqoop$field_map.put("machine_id", this.machine_id);
    __sqoop$field_map.put("model", this.model);
    __sqoop$field_map.put("age", this.age);
    __sqoop$field_map.put("component", this.component);
    __sqoop$field_map.put("component_description", this.component_description);
    __sqoop$field_map.put("error_id", this.error_id);
    __sqoop$field_map.put("errors_prior_24h", this.errors_prior_24h);
    return __sqoop$field_map;
  }

  public void getFieldMap0(Map<String, Object> __sqoop$field_map) {
    __sqoop$field_map.put("event_id", this.event_id);
    __sqoop$field_map.put("event_type", this.event_type);
    __sqoop$field_map.put("source_event_id", this.source_event_id);
    __sqoop$field_map.put("event_time", this.event_time);
    __sqoop$field_map.put("year", this.year);
    __sqoop$field_map.put("month", this.month);
    __sqoop$field_map.put("hour", this.hour);
    __sqoop$field_map.put("machine_id", this.machine_id);
    __sqoop$field_map.put("model", this.model);
    __sqoop$field_map.put("age", this.age);
    __sqoop$field_map.put("component", this.component);
    __sqoop$field_map.put("component_description", this.component_description);
    __sqoop$field_map.put("error_id", this.error_id);
    __sqoop$field_map.put("errors_prior_24h", this.errors_prior_24h);
  }

  public void setField(String __fieldName, Object __fieldVal) {
    if ("event_id".equals(__fieldName)) {
      this.event_id = (Integer) __fieldVal;
    }
    else    if ("event_type".equals(__fieldName)) {
      this.event_type = (String) __fieldVal;
    }
    else    if ("source_event_id".equals(__fieldName)) {
      this.source_event_id = (Integer) __fieldVal;
    }
    else    if ("event_time".equals(__fieldName)) {
      this.event_time = (java.sql.Timestamp) __fieldVal;
    }
    else    if ("year".equals(__fieldName)) {
      this.year = (Integer) __fieldVal;
    }
    else    if ("month".equals(__fieldName)) {
      this.month = (Integer) __fieldVal;
    }
    else    if ("hour".equals(__fieldName)) {
      this.hour = (Integer) __fieldVal;
    }
    else    if ("machine_id".equals(__fieldName)) {
      this.machine_id = (Integer) __fieldVal;
    }
    else    if ("model".equals(__fieldName)) {
      this.model = (String) __fieldVal;
    }
    else    if ("age".equals(__fieldName)) {
      this.age = (Integer) __fieldVal;
    }
    else    if ("component".equals(__fieldName)) {
      this.component = (String) __fieldVal;
    }
    else    if ("component_description".equals(__fieldName)) {
      this.component_description = (String) __fieldVal;
    }
    else    if ("error_id".equals(__fieldName)) {
      this.error_id = (String) __fieldVal;
    }
    else    if ("errors_prior_24h".equals(__fieldName)) {
      this.errors_prior_24h = (Integer) __fieldVal;
    }
    else {
      throw new RuntimeException("No such field: " + __fieldName);
    }
  }
  public boolean setField0(String __fieldName, Object __fieldVal) {
    if ("event_id".equals(__fieldName)) {
      this.event_id = (Integer) __fieldVal;
      return true;
    }
    else    if ("event_type".equals(__fieldName)) {
      this.event_type = (String) __fieldVal;
      return true;
    }
    else    if ("source_event_id".equals(__fieldName)) {
      this.source_event_id = (Integer) __fieldVal;
      return true;
    }
    else    if ("event_time".equals(__fieldName)) {
      this.event_time = (java.sql.Timestamp) __fieldVal;
      return true;
    }
    else    if ("year".equals(__fieldName)) {
      this.year = (Integer) __fieldVal;
      return true;
    }
    else    if ("month".equals(__fieldName)) {
      this.month = (Integer) __fieldVal;
      return true;
    }
    else    if ("hour".equals(__fieldName)) {
      this.hour = (Integer) __fieldVal;
      return true;
    }
    else    if ("machine_id".equals(__fieldName)) {
      this.machine_id = (Integer) __fieldVal;
      return true;
    }
    else    if ("model".equals(__fieldName)) {
      this.model = (String) __fieldVal;
      return true;
    }
    else    if ("age".equals(__fieldName)) {
      this.age = (Integer) __fieldVal;
      return true;
    }
    else    if ("component".equals(__fieldName)) {
      this.component = (String) __fieldVal;
      return true;
    }
    else    if ("component_description".equals(__fieldName)) {
      this.component_description = (String) __fieldVal;
      return true;
    }
    else    if ("error_id".equals(__fieldName)) {
      this.error_id = (String) __fieldVal;
      return true;
    }
    else    if ("errors_prior_24h".equals(__fieldName)) {
      this.errors_prior_24h = (Integer) __fieldVal;
      return true;
    }
    else {
      return false;    }
  }
}
